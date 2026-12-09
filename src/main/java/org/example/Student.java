package org.example;

import java.util.List;

public class Student {
    private static int nextId = 1;
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address Address;
    private Department department;
    private List<Course> registeredCourses;

    public enum Gender {
        MALE, FEMALE
    }


    public boolean registerCourse(Course course) {
        if (registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.add(course);
        course.getRegisteredStudents().add(this);

        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().add(null);
        }

        return true;
    }
}
