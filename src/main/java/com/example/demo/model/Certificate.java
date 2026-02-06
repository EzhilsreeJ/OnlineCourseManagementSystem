package com.example.demo.model;

import java.time.LocalDate;

public class Certificate {

    private Student student;
    private Course course;
    private LocalDate issueDate;

    public Certificate(Student student, Course course) {
        this.student = student;
        this.course = course;
        this.issueDate = LocalDate.now();
    }

    public String getIssueDate() {
        return issueDate.toString();
    }
}
