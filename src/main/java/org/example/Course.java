package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode
@Setter
@Getter
public class Course {
    private List<Student> registeredStudents = new ArrayList<>();
    private List<Assignment> assignments = new ArrayList<>();
    private List<Integer> finalScores = new ArrayList<>();  // Assuming we need it
    private String courseId;
    private static int nextId = 1;
    private Department department;
    private String courseName;
    private double credits;

    /**
     * Checks if the total weight of all assignments is 100%
     * @return true if the total weight of all assignments is 100%, else false
     */
    public boolean isAssignmentWeightValid() {
        double totalWeight = 0;

        for (Assignment assignment : assignments) {
            totalWeight += assignment.getWeight();
        }

        return totalWeight == 100;
    }

    /**
     * Registers a student in the course
     * @param student the student to register
     * @return true if registered, else false
     */
    public boolean registerStudent(Student student) {
        if (registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);
        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }

        finalScores.add(null);
        return true;
    }

    /**
     * Calculates the weighted average for each student
     * @return an array containing each student's average
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];

        for (int i = 0; i < registeredStudents.size(); i++) {
            double total = 0;

            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);

                if (score != null) {
                    total += score * assignment.getWeight() / 100;
                }
            }

            averages[i] = (int) Math.round(total);
        }

        return averages;
    }

    /**
     * Adds a new assignment to the course.
     * @param assignmentName the name of the assignment
     * @param weight the assignment weight
     * @return true after adding the assignment
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);
        assignments.add(assignment);

        for (Student student : registeredStudents) {
            assignment.getScores().add(null);
        }

        return true;
    }

    /**
     * Generates scores for all assignments and calculates final scores
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        int[] averages = calcStudentsAverage();

        finalScores.clear();

        for (int average : averages) {
            finalScores.add(average);
        }
    }


    /**
     * Displays the scores of all students in the course.
     */
    public void displayScores() {
        System.out.println("Course: " + courseName + "(" + courseId + ")");
        System.out.printf("%22s", "");

        for (Assignment assignment : assignments) {
            System.out.printf("%15s", assignment.getAssignmentName());
        }
        System.out.printf("%15s%n", "Final Score");

        for (int i = 0; i < registeredStudents.size(); i++) {
            Student student = registeredStudents.get(i);
            System.out.printf("        %-14s", student.getStudentName());

            for (Assignment assignment : assignments) {
                System.out.printf("%15s", assignment.getScores().get(i));
            }

            System.out.printf("%15s%n", finalScores.get(i));
        }

        System.out.printf("        %-14s", "Average");
        for (Assignment assignment : assignments) {
            System.out.printf("%15.0f", assignment.calcAssignmentAvg());
        }

        System.out.println();
    }

    /**
     * Returns a simplified string version of the course information
     * @return the course ID, name, credits, and department name
     */
    public String toSimplifiedString() {
        return courseId + ", " + courseName + ", " + credits + ", "
                + department.getDepartmentName();
    }

    /**
     * Returns the course information, assignments, and registered students
     * @return the course information as a string
     */
    @Override
    public String toString() {
        String assignmentList = "";
        String studentList = "";

        for (Assignment assignment : assignments) {
            assignmentList += assignment.toString() + "\n";
        }

        for (Student student : registeredStudents) {
            studentList += student.toSimplifiedString() + "\n";
        }

        return "Course ID: " + courseId +
                "\nCourse Name: " + courseName +
                "\nCredits: " + credits +
                "\nDepartment: " + department.getDepartmentName() +
                "\nAssignments:\n" + assignmentList +
                "\nRegistered Students:\n" + studentList +
                "\nAssignment Weights Valid: " + isAssignmentWeightValid();
    }

    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }

    public Course(String courseName, double credits, Department department) {
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.courseId = String.format("C-%s-%02d", department.getDepartmentId(), nextId++);
    }
}
