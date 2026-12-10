/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

/**
 *
 * @author gogo0
 */

public class Book {
    private int bookId;
    private String title;
    private String author;
    private String genre;
    private int publishYear;
    private double price;
    private int quantity;

    // нова книга – още няма id (базата го дава при INSERT)
    public Book(String title, String author, String genre,
                int publishYear, double price, int quantity) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.publishYear = publishYear;
        this.price = price;
        this.quantity = quantity;
    }

    public Book(int bookId, String title, String author, String genre,
                int publishYear, double price, int quantity) {
        this(title, author, genre, publishYear, price, quantity);
        this.bookId = bookId;
    }

    public boolean isInStock() {
        return quantity > 0;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    public int getPublishYear() {
        return publishYear;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setPublishYear(int publishYear) {
        this.publishYear = publishYear;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }


    public Object[] getProperties() {
        return new Object[]{bookId, title, author, genre, publishYear,
            String.format("%.2f €", price), quantity};
    }

    @Override
    public String toString() {
        return title + " – " + author;
    }
}
