package com.example.demo.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Assignment {

    private int id;
    private String title;
    private int maxMarks;
    private LocalDate deadline;
    private int numberOfQuestions;
    private List<Submission> submissions = new ArrayList<>();
    private List<String> questions = new ArrayList<>();

    public Assignment(int id, String title, int maxMarks,
                      LocalDate deadline, int numberOfQuestions) {
        this.id = id;
        this.title = title;
        this.maxMarks = maxMarks;
        this.deadline = deadline;
        this.numberOfQuestions = numberOfQuestions;
    }

    public String getTitle() {
        return title;
    }

    public int getMaxMarks() {
        return maxMarks;
    }

    public int getNumberOfQuestions() {
        return numberOfQuestions;
    }

    public List<Submission> getSubmissions() {
        return submissions;
    }

    public void addSubmission(Submission submission) {
        submissions.add(submission);
    }

    public boolean isDeadlinePassed() {
        return deadline.isBefore(LocalDate.now());
    }
    public void addQuestion(String question) {
        questions.add(question);
    }

    public List<String> getQuestions() {
        return questions;
    }

}
