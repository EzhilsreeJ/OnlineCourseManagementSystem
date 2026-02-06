package com.example.demo;

import com.example.demo.model.*;
import com.example.demo.util.ConsoleUtil;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HelloApplication {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// Instructor
		Instructor instructor = new Instructor(1, "Dr. Smith");

		// Course
		List<Course> courses = new ArrayList<>();


		Course c1 = new Course(1, "Spring Boot Fundamentals", 2000, instructor);
		c1.addLesson(new Lesson(1, "Intro to Spring Boot", "Basics"));
		c1.addAssignment(new Assignment(1, "Spring Boot Assignment", 100, LocalDate.now().plusDays(7), 1));

		Course c2 = new Course(2, "Java Basics", 1500, instructor);
		c2.addLesson(new Lesson(1, "Java Intro", "Syntax"));
		c2.addAssignment(new Assignment(1, "Java Assignment", 100, LocalDate.now().plusDays(7), 1));

		courses.add(c1);
		courses.add(c2);


		// Assignment
//		Assignment assignment = new Assignment(
//				1,
//				"Spring Boot Basics Assignment",
//				100,
//				LocalDate.now().plusDays(7),
//				10   // number of questions
//		);


		// Student
		Student student = new Student(101, "Alice", "alice@gmail.com");

		int roleChoice;

		do {
			ConsoleUtil.header("ONLINE COURSE MANAGEMENT SYSTEM");

			System.out.println("""
                Select Role
                1. Student
                2. Instructor
                0. Exit
                """);

			System.out.print("Enter choice: ");
			roleChoice = sc.nextInt();
			sc.nextLine();

			switch (roleChoice) {
				case 1 -> studentMenu(sc, student, courses);
				case 2 -> instructorMenu(sc, instructor, courses);
				case 0 -> ConsoleUtil.info("Exiting application...");
				default -> ConsoleUtil.error("Invalid role selection");
			}

		} while (roleChoice != 0);

		sc.close();
	}

	// ================= STUDENT MENU =================
	private static void studentMenu(
			Scanner sc,
			Student student,
			List<Course> courses
	) {
		Enrollment enrollment = null;
		Course selectedCourse = null;

		int choice;

		do {
			ConsoleUtil.header("STUDENT DASHBOARD");

			System.out.println("""
                1. Enroll in Course
                2. Make Payment
                3. View Course Details
                4. View Lessons
                5. Submit Assignment
                6. Complete Course
                7. View Certificate
                0. Back
                """);

			System.out.print("Select option: ");
			choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {

				case 1 -> {
					System.out.println("\nAvailable Courses:");
					for (int i = 0; i < courses.size(); i++) {
						Course c = courses.get(i);
						System.out.println((i + 1) + ". " + c.getTitle() + " (₹" + c.getPrice() + ")");
					}

					System.out.print("Select course number: ");
					int courseChoice = sc.nextInt();
					sc.nextLine();

					if (courseChoice < 1 || courseChoice > courses.size()) {
						ConsoleUtil.error("Invalid course selection");
						break;
					}

					selectedCourse = courses.get(courseChoice - 1);

					Enrollment existing = student.getEnrollment(selectedCourse);
					if (existing != null) {
						ConsoleUtil.info("Already enrolled in this course");
						break;
					}

					enrollment = new Enrollment(
							1, student, selectedCourse
					);

					student.enrollCourse(enrollment);
					ConsoleUtil.success("Enrolled in " + selectedCourse.getTitle());
				}


				case 2 -> {
					if (enrollment == null) {
						ConsoleUtil.error("Enroll before payment");
					} else if (enrollment.isPaymentDone()) {
						ConsoleUtil.info("Payment already completed");
					} else {
						enrollment.addPayment(
								new Payment(1, selectedCourse.getPrice(), "UPI")
						);
					}
				}

				case 3 -> {
					if (!canAccessCourse(enrollment)) break;
					selectedCourse.showCourseDetails();
				}

				case 4 -> {
					if (!canAccessCourse(enrollment)) break;
					selectedCourse.showLessons();
				}

				case 5 -> {
					if (!canAccessCourse(enrollment)) break;

					Assignment a = selectedCourse.getAssignments().get(0);

					System.out.println("\n--- Assignment Questions ---");
					StringBuilder answers = new StringBuilder();

					int qNo = 1;
					for (String q : a.getQuestions()) {
						System.out.println("Q" + qNo + ": " + q);
						System.out.print("Your answer: ");
						answers.append("Q").append(qNo)
								.append(": ")
								.append(sc.nextLine())
								.append("\n");
						qNo++;
					}

					student.submitAssignment(a, answers.toString());
					ConsoleUtil.success("Assignment submitted successfully");
				}


				case 6 -> {
					if (!canAccessCourse(enrollment)) break;
					enrollment.completeCourse();
				}

				case 7 -> {
					if (enrollment == null || !enrollment.isCompleted()) {
						ConsoleUtil.error("Certificate not available");
					} else {
						enrollment.viewCertificate();
					}
				}

				case 0 -> ConsoleUtil.info("Returning to role selection");

				default -> ConsoleUtil.error("Invalid option");
			}

		} while (choice != 0);
	}

	// ================= ACCESS CHECK =================
	private static boolean canAccessCourse(Enrollment enrollment) {
		if (enrollment == null) {
			ConsoleUtil.error("Enrollment required");
			return false;
		}
		if (!enrollment.isPaymentDone()) {
			ConsoleUtil.error("Payment required");
			return false;
		}
		return true;
	}

	// ================= INSTRUCTOR MENU =================
	private static void instructorMenu(
			Scanner sc,
			Instructor instructor,
			List<Course> courses
	) {
		System.out.println("Select Course:");
		for (int i = 0; i < courses.size(); i++) {
			System.out.println((i + 1) + ". " + courses.get(i).getTitle());
		}

		int courseChoice = sc.nextInt();
		sc.nextLine();

		if (courseChoice < 1 || courseChoice > courses.size()) {
			ConsoleUtil.error("Invalid course selection");
			return;
		}

		Course course = courses.get(courseChoice - 1);
		ConsoleUtil.success("Managing course: " + course.getTitle());

		int choice;

		do {
			ConsoleUtil.header("INSTRUCTOR DASHBOARD");

			System.out.println("""
                1. Add Lesson
                2. Add Assignment
                3. Review Submissions
                4. Grade Assignment
                0. Back
                """);

			System.out.print("Select option: ");
			choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {

				case 1 -> {
					System.out.print("Lesson title: ");
					String title = sc.nextLine();
					course.addLesson(
							new Lesson(
									course.getLessons().size() + 1,
									title,
									"Content"
							)
					);
					ConsoleUtil.success("Lesson added to " + course.getTitle());
					ConsoleUtil.info("Total lessons: " + course.getLessons().size());


				}

				case 2 -> {
					System.out.print("Enter number of questions: ");
					int qCount = sc.nextInt();
					sc.nextLine();

					Assignment newAssignment = new Assignment(
							course.getAssignments().size() + 1,
							"Assignment " + (course.getAssignments().size() + 1),
							100,
							LocalDate.now().plusDays(7),
							qCount
					);

					for (int i = 1; i <= qCount; i++) {
						System.out.print("Enter Question " + i + ": ");
						String question = sc.nextLine();
						newAssignment.addQuestion(question);
					}

					course.addAssignment(newAssignment);

					ConsoleUtil.success("Assignment added successfully");
					ConsoleUtil.info("Total assignments: " + course.getAssignments().size());
				}




				case 3 -> {
					if (course.getAssignments().isEmpty()) {
						ConsoleUtil.error("No assignments created yet");
						break;
					}
					instructor.reviewSubmissions(course.getAssignments().get(0));
				}


				case 4 -> {
					if (course.getAssignments().isEmpty()) {

						ConsoleUtil.error("No assignments available to grade");
						break;
					}

					Assignment a = course.getAssignments().get(0);

					if (a.getSubmissions().isEmpty()) {
						ConsoleUtil.error("No submissions available for grading");
						break;
					}

					Submission s = a.getSubmissions().get(0);
					instructor.gradeSubmission(s, 85);
				}


				case 0 -> ConsoleUtil.info("Returning to role selection");

				default -> ConsoleUtil.error("Invalid option");
			}

		} while (choice != 0);
	}
}
