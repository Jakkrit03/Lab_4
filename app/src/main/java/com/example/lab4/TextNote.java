package com.example.lab4;

public class TextNote extends Note {
    private String content;

    // Constructor
    public TextNote(String title, String createdDate, String content) {
        super(title, createdDate);
        this.content = content;
    }


    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public void getSummary() {
        System.out.println("Title: " + getTitle());
        System.out.println("Date: " + getCreatedDate());
        System.out.println("Content: " + content);
    }
}