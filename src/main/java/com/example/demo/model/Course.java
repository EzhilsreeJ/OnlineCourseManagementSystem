package com.example.demo.model;

import java.util.ArrayList;
import java.util.List;

public class Course {

    private int courseId;
    private String title;
    private double price;
    private Instructor instructor;
    private List<Lesson> lessons = new ArrayList<>();
    private List<Assignment> assignments = new ArrayList<>();

    public Course(int courseId, String title, double price, Instructor instructor) {
        this.courseId = courseId;
        this.title = title;
        this.price = price;
        this.instructor = instructor;
    }

    public void addLesson(Lesson lesson) {
        lessons.add(lesson);
    }

    public void addAssignment(Assignment assignment) {
        assignments.add(assignment);
    }

    public double getPrice() {
        return price;
    }

    public String getTitle() {
        return title;
    }

    public List<Lesson> getLessons() {
        return lessons;
    }

    public List<Assignment> getAssignments() {
        return assignments;
    }

    public void showCourseDetails() {
        System.out.println("Course Name : " + title);
        System.out.println("Instructor  : " + instructor.getName());
        System.out.println("Price       : ₹" + price);
    }

    public void showLessons() {
        System.out.println("\n--- Lessons ---");
        if (lessons.isEmpty()) {
            System.out.println("No lessons available");
            return;
        }
        for (Lesson l : lessons) {
            System.out.println("• " + l.getTitle());
        }
    }

    public void showSyllabus() {
        System.out.println("\n[INFO] Fetching course syllabus...");
        System.out.println("Course Title : " + title);
        System.out.println("Instructor   : " + instructor.getName());
        System.out.println("Course Fee   : ₹" + price);

        System.out.println("\n--- Lessons ---");
        for (Lesson l : lessons) {
            System.out.println("• " + l.getTitle());
        }

        System.out.println("\n--- Assignments ---");
        for (Assignment a : assignments) {
            System.out.println("• " + a.getTitle()
                    + " | Questions: " + a.getNumberOfQuestions()
                    + " | Max Marks: " + a.getMaxMarks());

        }

        System.out.println("\n[INFO] Syllabus displayed successfully\n");
    }
}
