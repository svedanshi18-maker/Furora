
package com.furora.servlet;

import com.furora.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/messages")
public class MessagesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        int currentUserId = (Integer) session.getAttribute("userId");

        String otherUserIdParameter = request.getParameter("userId");

        try (Connection connection = DBConnection.getConnection()) {

            // No userId means show the inbox
            if (otherUserIdParameter == null ||
                    otherUserIdParameter.trim().isEmpty()) {

                List<Conversation> conversations = new ArrayList<>();

                String sql =
                        "SELECT u.id AS other_user_id, " +
                        "u.name AS other_user_name, " +
                        "m.message AS last_message, " +
                        "m.sent_at AS last_sent_at " +
                        "FROM messages m " +
                        "JOIN users u ON u.id = " +
                        "CASE WHEN m.sender_id = ? " +
                        "THEN m.receiver_id ELSE m.sender_id END " +
                        "WHERE (m.sender_id = ? OR m.receiver_id = ?) " +
                        "AND NOT EXISTS (" +
                        "SELECT 1 FROM messages newer " +
                        "WHERE ((newer.sender_id = ? AND newer.receiver_id = u.id) " +
                        "OR (newer.sender_id = u.id AND newer.receiver_id = ?)) " +
                        "AND (newer.sent_at > m.sent_at " +
                        "OR (newer.sent_at = m.sent_at AND newer.id > m.id))" +
                        ") ORDER BY m.sent_at DESC, m.id DESC";

                try (PreparedStatement statement =
                             connection.prepareStatement(sql)) {

                    statement.setInt(1, currentUserId);
                    statement.setInt(2, currentUserId);
                    statement.setInt(3, currentUserId);
                    statement.setInt(4, currentUserId);
                    statement.setInt(5, currentUserId);

                    try (ResultSet rs = statement.executeQuery()) {

                        while (rs.next()) {
                            conversations.add(new Conversation(
                                    rs.getInt("other_user_id"),
                                    rs.getString("other_user_name"),
                                    rs.getString("last_message"),
                                    rs.getTimestamp("last_sent_at")
                            ));
                        }
                    }
                }

                request.setAttribute("conversations", conversations);
                request.setAttribute("isInbox", true);

            } else {

                int otherUserId;

                try {
                    otherUserId = Integer.parseInt(otherUserIdParameter);
                } catch (NumberFormatException e) {
                    response.sendError(400, "Invalid user ID.");
                    return;
                }

                if (otherUserId == currentUserId) {
                    response.sendError(400, "Invalid conversation.");
                    return;
                }

                List<Message> messages = new ArrayList<>();

                String sql =
                        "SELECT m.id, m.sender_id, m.receiver_id, " +
                        "m.message, m.sent_at, u.name AS sender_name " +
                        "FROM messages m " +
                        "JOIN users u ON m.sender_id = u.id " +
                        "WHERE (m.sender_id = ? AND m.receiver_id = ?) " +
                        "OR (m.sender_id = ? AND m.receiver_id = ?) " +
                        "ORDER BY m.sent_at ASC";

                try (PreparedStatement statement =
                             connection.prepareStatement(sql)) {

                    statement.setInt(1, currentUserId);
                    statement.setInt(2, otherUserId);
                    statement.setInt(3, otherUserId);
                    statement.setInt(4, currentUserId);

                    try (ResultSet rs = statement.executeQuery()) {

                        while (rs.next()) {
                            messages.add(new Message(
                                    rs.getInt("id"),
                                    rs.getInt("sender_id"),
                                    rs.getInt("receiver_id"),
                                    rs.getString("message"),
                                    rs.getTimestamp("sent_at"),
                                    rs.getString("sender_name")
                            ));
                        }
                    }
                }

                request.setAttribute("messages", messages);
                request.setAttribute("otherUserId", otherUserId);
                request.setAttribute("isInbox", false);
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(500, "Unable to load messages.");
            return;
        }

        request.getRequestDispatcher("/messages.jsp")
                .forward(request, response);
    }

    public static class Conversation {
        private int otherUserId;
        private String otherUserName;
        private String lastMessage;
        private java.sql.Timestamp lastSentAt;

        public Conversation(int otherUserId, String otherUserName,
                            String lastMessage,
                            java.sql.Timestamp lastSentAt) {
            this.otherUserId = otherUserId;
            this.otherUserName = otherUserName;
            this.lastMessage = lastMessage;
            this.lastSentAt = lastSentAt;
        }

        public int getOtherUserId() {
            return otherUserId;
        }

        public String getOtherUserName() {
            return otherUserName;
        }

        public String getLastMessage() {
            return lastMessage;
        }

        public java.sql.Timestamp getLastSentAt() {
            return lastSentAt;
        }
    }

    public static class Message {
        private int id;
        private int senderId;
        private int receiverId;
        private String message;
        private java.sql.Timestamp sentAt;
        private String senderName;

        public Message(int id, int senderId, int receiverId,
                       String message, java.sql.Timestamp sentAt,
                       String senderName) {
            this.id = id;
            this.senderId = senderId;
            this.receiverId = receiverId;
            this.message = message;
            this.sentAt = sentAt;
            this.senderName = senderName;
        }

        public int getId() {
            return id;
        }

        public int getSenderId() {
            return senderId;
        }

        public int getReceiverId() {
            return receiverId;
        }

        public String getMessage() {
            return message;
        }

        public java.sql.Timestamp getSentAt() {
            return sentAt;
        }

        public String getSenderName() {
            return senderName;
        }
    }
}
