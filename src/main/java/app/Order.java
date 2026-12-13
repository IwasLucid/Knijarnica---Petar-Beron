/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

/**
 *
 * @author gogo0
 */
public class Order {
    private int orderId;
    private int userId;
    private int bookId;
    private int quantity;
    private double total;
    private String orderDate;
    private String bookTitle;
    private String clientName;
    
     // tova e pri nova porachka predi INSERT
    public Order(int userId, int bookId, int quantity, double total, String orderDate) {
        this.userId = userId;
        this.bookId = bookId;
        this.quantity = quantity;
        this.total = total;
        this.orderDate = orderDate;
    }

    //tova e sled INSERT, toest kato e prochetena ot bazata
    public Order(int orderId, int userId, int bookId, int quantity, double total,
                 String orderDate, String bookTitle, String clientName) {
        this(userId, bookId, quantity, total, orderDate);
        this.orderId = orderId;
        this.bookTitle = bookTitle;
        this.clientName = clientName;
    }

    public int getOrderId() {
        return orderId;
    }

    public int getUserId() {
        return userId;
    }

    public int getBookId() {
        return bookId;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotal() {
        return total;
    }

    public String getOrderDate() {
        return orderDate;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public String getClientName() {
        return clientName;
    }

    // ред за таблицата на служителя (с името на клиента)
    public Object[] getProperties() {
        return new Object[]{orderId, orderDate, clientName, bookTitle,
            quantity, String.format("%.2f €", total)};
    }

    // ред за таблицата „Моите поръчки“ на клиента
    public Object[] getClientProperties() {
        return new Object[]{orderId, orderDate, bookTitle,
            quantity, String.format("%.2f €", total)};
    }

   @Override
    public String toString() {
        return "№" + orderId + " | " + orderDate + " | " + clientName + " | "
                + bookTitle + " | " + quantity + " бр. | " + total + " €";
    }
}
