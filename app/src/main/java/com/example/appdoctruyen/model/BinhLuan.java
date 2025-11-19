package com.example.appdoctruyen.model;

public class BinhLuan {
    private int id;
    private String userName;
    private String content;
    private int userId;

    public BinhLuan(int id, String userName, String content, int userId) {
        this.id = id;
        this.userName = userName;
        this.content = content;
        this.userId = userId;
    }

    public int getId() {
        return id;
    }

    public String getUserName() {
        return userName;
    }

    public String getContent() {
        return content;
    }

    public int getUserId() {
        return userId;
    }
}