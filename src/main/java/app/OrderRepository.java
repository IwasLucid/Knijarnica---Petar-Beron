/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author gogo0
 */
public class OrderRepository {
    
    private final Connection conn;
    
    private static final String SELECT_ORDERS = """
        SELECT o.OrderId, o.UserId, o.BookId, o.Quantity, o.Total, o.OrderDate,
               b.Title, u.FullName
        FROM Orders o
        JOIN Books b ON b.BookId = o.BookId
        JOIN Users u ON u.UserId = o.UserId
    """;

    public OrderRepository(Connect db) {
        conn = db.getConnection();
    }

    private Order readOrder(ResultSet rs) throws SQLException {
        return new Order(rs.getInt("OrderId"), rs.getInt("UserId"),
                rs.getInt("BookId"), rs.getInt("Quantity"), rs.getDouble("Total"),
                rs.getString("OrderDate"), rs.getString("Title"),
                rs.getString("FullName"));
    }

    // SELECT sus vsichki porachki za slujitelya
    public List<Order> loadAll() throws SQLException {
        String sql = SELECT_ORDERS + " ORDER BY o.OrderDate DESC";
        List<Order> result = new ArrayList<>();
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                result.add(readOrder(rs));
            }
        }
        return result;
    }

    // SELECT с WHERE poruchki na opredelen klient
    public List<Order> loadByUser(int userId) throws SQLException {
        String sql = SELECT_ORDERS + " WHERE o.UserId = ? ORDER BY o.OrderDate DESC";
        List<Order> result = new ArrayList<>();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    result.add(readOrder(rs));
                }
            }
        }
        return result;
    }
    
    public int CountOrders() throws SQLException{
        String sql = """
                     SELECT count(*) AS count FROM Orders
                     """;
        int count=0;
        try(PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
        ){
            if (rs.next()) {
                count = rs.getInt("count");
            }
        }
        return count;
    }

    // Br porachki za dadena kniga
    public int countByBook(int bookId) throws SQLException {
        String sql = "SELECT COUNT(*) AS cnt FROM Orders WHERE BookId = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, bookId);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? rs.getInt("cnt") : 0;
            }
        }
    }

    public int insert(Order o) throws SQLException {
        String sql = """
            INSERT INTO Orders (UserId, BookId, Quantity, Total, OrderDate)
            VALUES (?, ?, ?, ?, ?)
        """;
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, o.getUserId());
            stmt.setInt(2, o.getBookId());
            stmt.setInt(3, o.getQuantity());
            stmt.setDouble(4, o.getTotal());
            stmt.setString(5, o.getOrderDate());
            return stmt.executeUpdate();
        }
    }
    public int delete(int orderId) throws SQLException {
        String sql = "DELETE FROM Orders WHERE OrderId = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, orderId);
            return stmt.executeUpdate();
        }
    }
}


