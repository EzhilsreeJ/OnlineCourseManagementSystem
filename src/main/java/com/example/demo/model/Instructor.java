package com.example.demo.model;

import java.util.ArrayList;
import java.util.List;

public class Instructor {

    private int instructorId;
    private String name;
    private List<Course> courses = new ArrayList<>();

    public Instructor(int instructorId, String name) {
        this.instructorId = instructorId;
        this.name = name;
    }

    public void createCourse(Course course) {
        courses.add(course);
        System.out.println("Course created by instructor");
    }

    public void gradeSubmission(Submission submission, int marks) {

        System.out.println("\n[PROCESS] Assignment Evaluation Started");
        System.out.println("→ Reviewing submission...");
        System.out.println("→ Assigning marks...");

        submission.setMarks(marks);
        submission.setStatus("GRADED");

        System.out.println("→ Final Marks: " + marks);
        System.out.println("[PROCESS COMPLETED] Assignment graded successfully\n");
    }

    public void viewSubmissions(Assignment assignment) {

        System.out.println("\n[INSTRUCTOR PANEL]");
        System.out.println("→ Retrieving student submissions...");

        if (assignment.getSubmissions().isEmpty()) {
            System.out.println("→ No submissions available\n");
            return;
        }

        for (Submission s : assignment.getSubmissions()) {
            System.out.println("Student: " + s.getStudent().getName());
            System.out.println("Status : " + s.getStatus());
            System.out.println("---------------------------");
        }
    }

    public String getName() {
        return  name;
    }
    public void reviewSubmissions(Assignment assignment) {
        if (assignment.getSubmissions().isEmpty()) {
            System.out.println("No submissions yet");
            return;
        }
        for (Submission s : assignment.getSubmissions()) {
            System.out.println("Student : " + s.getStudent().getName());
            System.out.println("Status  : " + s.getStatus());
            System.out.println("---------------------");
        }
    }


}

