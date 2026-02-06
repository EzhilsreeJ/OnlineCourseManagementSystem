package com.example.demo.model;

public class Lesson {

    private int lessonId;
    private String title;
    private String content;

    public Lesson(int lessonId, String title, String content) {
        this.lessonId = lessonId;
        this.title = title;
        this.content = content;
    }
    public String getTitle() {
        return title;
    }


}
