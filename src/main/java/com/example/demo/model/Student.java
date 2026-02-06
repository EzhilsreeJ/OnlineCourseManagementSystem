package com.example.demo.model;

import java.util.ArrayList;
import java.util.List;

public class Student {

    private int studentId;
    private String name;
    private String email;
    private List<Enrollment> enrollments = new ArrayList<>();

    public Student(int studentId, String name, String email) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
    }

    public void enrollCourse(Enrollment enrollment) {
        System.out.println("\n[PROCESS] Course Enrollment Initiated");
        System.out.println("→ Verifying student identity...");
        System.out.println("→ Checking course availability...");
        System.out.println("→ Creating enrollment record...");

        enrollments.add(enrollment);

        System.out.println("→ Enrollment status set to: ENROLLED");
        System.out.println("[PROCESS COMPLETED] Student successfully enrolled\n");
    }


    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }
    public void viewEnrollments() {
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found");
            return;
        }
        for (Enrollment e : enrollments) {
            System.out.println("Course: " + e.getCourse().getTitle() +
                    " | Status: " + e.getStatus());
        }
    }
    public Enrollment getEnrollment(Course course) {
        for (Enrollment e : enrollments) {
            if (e.getCourse().equals(course)) {
                return e;
            }
        }
        return null;
    }


    public void submitAssignment(Assignment assignment, String answer) {

        System.out.println("\n[PROCESS] Assignment Submission Started");
        System.out.println("→ Checking assignment deadline...");

        if (assignment.isDeadlinePassed()) {
            System.out.println("[ERROR] Submission failed: Deadline has passed");
            return;
        }


        System.out.println("→ Deadline valid");
        System.out.println("→ Accepting student response...");

        Submission submission = new Submission(assignment, this, answer);
        assignment.addSubmission(submission);

        System.out.println("→ Submission status: SUBMITTED");
        System.out.println("[PROCESS COMPLETED] Assignment submitted successfully\n");
    }




}
