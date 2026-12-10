/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

/**
 *
 * @author gogo0
 */
public class User {
    private int userId;
    private String username;
    private String fullName;
    private String role;
    private String photo;  

    public User(int userId, String username, String fullName, String role, String photo) {
        this.userId = userId;
        this.username = username;
        this.fullName = fullName;
        this.role = role;
        this.photo = photo;
    }

    public boolean isAdmin() {//zapomni
        return "admin".equals(role);
    }

    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getFullName() {
        return fullName;
    }

    public String getRole() {
        return role;
    }

    public String getPhoto() {
        return photo;
    }

    @Override
    public String toString() {
        return fullName + " (" + username + ")";
    }
}
