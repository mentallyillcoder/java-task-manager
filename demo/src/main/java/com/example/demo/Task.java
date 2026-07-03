package com.example.demo;

public class Task {
    private Long id;
    private String title;

    // Constructor
    public Task(Long id, String title) {
        this.id = id;
        this.title = title;
    }

    // Getters
    public Long getId() { return id; }
    public String getTitle() { return title; }
}