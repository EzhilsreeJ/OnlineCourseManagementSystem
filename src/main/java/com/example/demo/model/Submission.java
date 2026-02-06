package com.example.demo.model;

public class Submission {

    private Assignment assignment;
    private Student student;
    private String answer;
    private int marks;
    private String status;

    public Submission(Assignment assignment, Student student, String answer) {
        this.assignment = assignment;
        this.student = student;
        this.answer = answer;
        this.status = "SUBMITTED";
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    public void viewResult() {
        if ("GRADED".equals(status)) {
            System.out.println("Marks: " + marks);
        } else {
            System.out.println("Not graded yet");
        }
    }
    public Student getStudent() {
        return student;
    }

    public String getStatus() {
        return status;
    }

    public int getMarks() {
        return marks;
    }

}
