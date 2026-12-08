package com.smarttrack.model;

public class User {
    private int userId;
    private String name, email, role;
    public User() {}
    public User(int userId, String name, String email, String role) { this.userId=userId; this.name=name; this.email=email; this.role=role; }
    public int getUserId(){return userId;} public void setUserId(int v){userId=v;}
    public String getName(){return name;} public void setName(String v){name=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getRole(){return role;} public void setRole(String v){role=v;}
}