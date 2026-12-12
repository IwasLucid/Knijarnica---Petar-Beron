package app;

import java.sql.*;

// Всички заявки към таблица Users
public class UserRepository {
    private final Connection conn;

    public UserRepository(Connect db) {
        conn = db.getConnection();
    }

    // Вход: връща User при вярно име и парола, иначе null
    public User login(String username, char[] password) throws SQLException {
        String sql = """
            SELECT UserId, Username, FullName, Role, Photo
            FROM Users
            WHERE Username = ? AND Password = ?
        """;
        User user = null;
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, new String(password));
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    user = new User(rs.getInt("UserId"), rs.getString("Username"),
                            rs.getString("FullName"), rs.getString("Role"),
                            rs.getString("Photo"));
                }
            }
        }
        return user;
    }
    public boolean exists(String username) throws SQLException {
        String sql = "SELECT COUNT(*) FROM Users WHERE Username = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }
    public int insert(String username, char[] password, String fullName, String role,
                      String phone, String email, String photo) throws SQLException {
        String sql = """
            INSERT INTO Users (Username, Password, FullName, Role, Phone, Email, Photo)
            VALUES (?, ?, ?, ?, ?, ?, ?)
        """;
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, new String(password));
            stmt.setString(3, fullName);
            stmt.setString(4, role);
            stmt.setString(5, phone);
            stmt.setString(6, email);
            stmt.setString(7, photo);
            return stmt.executeUpdate();
        }
    }
    
    
}
