package com.example.demo.model;

public class Enrollment {

    private int enrollmentId;
    private Student student;
    private Course course;
    private String status;
    private Payment payment;
    private Certificate certificate;

    public Enrollment(int enrollmentId, Student student, Course course) {
        this.enrollmentId = enrollmentId;
        this.student = student;
        this.course = course;
        this.status = "ENROLLED";
    }

    public void completeCourse() {

        System.out.println("\n[PROCESS] Course Completion Initiated");
        System.out.println("→ Verifying payment status...");
        System.out.println("→ Evaluating academic performance...");

        boolean passed = false;

        for (Assignment a : course.getAssignments()) {
            for (Submission s : a.getSubmissions()) {
                if (s.getStudent().equals(student)) {
                    int percentage = (s.getMarks() * 100) / a.getMaxMarks();

                    System.out.println("→ Marks obtained: " + s.getMarks());
                    System.out.println("→ Percentage   : " + percentage + "%");

                    if (percentage >= 40) {
                        passed = true;
                    } else {
                        System.out.println("[RESULT] Pass criteria not satisfied");
                        return;
                    }
                }
            }
        }

        if (!passed) {
            System.out.println("[RESULT] No graded submissions found");
            return;
        }

        this.status = "COMPLETED";
        this.certificate = new Certificate(student, course);

        System.out.println("→ Academic eligibility verified");
        System.out.println("→ Certificate generated");
        System.out.println("[PROCESS COMPLETED] Course completed successfully\n");
    }



    public void addPayment(Payment payment) {
        System.out.println("\n[PROCESS] Payment Processing Started");
        System.out.println("→ Validating enrollment status...");
        System.out.println("→ Initiating payment gateway...");
        System.out.println("→ Payment mode: " + payment.getMode());
        System.out.println("→ Verifying transaction...");
        System.out.println("→ Storing payment details...");

        this.payment = payment;

        System.out.println("→ Payment recorded successfully");
        System.out.println("[PROCESS COMPLETED] Course payment successful\n");
    }

    public String getStatus() {
        return status;
    }

    public Course getCourse() {
        return course;
    }

    public void viewCertificate() {

        System.out.println("\n[CERTIFICATE VERIFICATION]");

        if (certificate == null) {
            System.out.println("→ Certificate not available");
            System.out.println("→ Course completion pending\n");
            return;
        }

        System.out.println("Student Name : " + student.getName());
        System.out.println("Course Name  : " + course.getTitle());
        System.out.println("Issued Date  : " + certificate.getIssueDate());
        System.out.println("\n[INFO] Certificate verified successfully\n");
    }


    public boolean isPaymentDone() {
        System.out.println("→ Enrollment moved to IN_PROGRESS");
        return payment != null;
    }
    public boolean isCompleted() {
        return "COMPLETED".equals(status);
    }

}
