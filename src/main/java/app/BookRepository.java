/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author gogo0
 */
public class BookRepository {
    private final Connection conn;
    public BookRepository(Connect db){
        conn = db.getConnection();
    }
    
    public Book readBook(ResultSet rs) throws SQLException{
        return new Book(rs.getInt("BookId"), rs.getString("Title"),rs.getString("Author"), rs.getString("Genre"),
                rs.getInt("PublishYear"), rs.getDouble("Price"),rs.getInt("Quantity")); 
    }
    public List<Book> loadAll() throws SQLException{
        String sql = """
                     SELECT BookId, Title, Author, Genre, PublishYear, Price, Quantity
                     FROM Books
                     ORDER BY Title
                     """;
         List<Book> books = new ArrayList<>();
         try (PreparedStatement stmt = conn.prepareStatement(sql)){
            try(ResultSet rs = stmt.executeQuery()){
                while(rs.next()){
                    books.add(readBook(rs));
                }
            }
        }
        return books;
        
    }
    
    public List<String> loadGenres() throws SQLException {
        String sql = "SELECT DISTINCT Genre FROM Books ORDER BY Genre";
        List<String> result = new ArrayList<>();
        try (PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                result.add(rs.getString("Genre"));
            }
        }
        return result;
    }
    
    public int add(Book b) throws SQLException{
        
     String sql = """
                  INSERT INTO Books (Title, Author, Genre, PublishYear, Price, Quantity)
                              VALUES (?, ?, ?, ?, ?, ?)
                  """;
     
    try(PreparedStatement stmt = conn.prepareStatement(sql)){
        stmt.setString(1, b.getTitle());
            stmt.setString(2, b.getAuthor());
            stmt.setString(3, b.getGenre());
            stmt.setInt(4, b.getPublishYear());
            stmt.setDouble(5, b.getPrice());
            stmt.setInt(6, b.getQuantity());
            return stmt.executeUpdate();
    }
    }
    
  public int delete(int bookId) throws SQLException {
        String sql = "DELETE FROM Books WHERE BookId = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, bookId);
            return stmt.executeUpdate();
        }
    }
        
   public int update(Book b) throws SQLException {
        String sql = """
            UPDATE Books
            SET Title = ?, Author = ?, Genre = ?, PublishYear = ?, Price = ?, Quantity = ?
            WHERE BookId = ?
        """;
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, b.getTitle());
            stmt.setString(2, b.getAuthor());
            stmt.setString(3, b.getGenre());
            stmt.setInt(4, b.getPublishYear());
            stmt.setDouble(5, b.getPrice());
            stmt.setInt(6, b.getQuantity());
            stmt.setInt(7, b.getBookId());
            return stmt.executeUpdate();
        }
    }
   
    public List<Book> loadByGenre(String genre) throws SQLException {
        String sql = """
                     SELECT BookId, Title, Author, Genre, PublishYear, Price, Quantity
                     FROM Books
                     WHERE Genre = ?
                     ORDER BY Title
                     """;
        List<Book> books = new ArrayList<>();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, genre);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    books.add(readBook(rs));
                }
            }
        }
        return books;
    }
   
}   