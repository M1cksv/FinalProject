package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode
@Getter
@Setter
public class Student {
    private static int nextId = 1;
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;

    public enum Gender {
        MALE, FEMALE
    }

    /**
     * Returns true if the course isn't already registered
     * Adds the course to the student's registered courses
     * and adds the student to the course's registered students
     *
     * @param course the course
     * @return true if successfully registered, otherwise false
     */
    public boolean registerCourse(Course course) {
        if (registeredCourses.contains(course)) {
            return false;
        }

        if (!course.registerStudent(this)) {
            return false;
        }

        registeredCourses.add(course);
        return true;
    }


    /**
     * Removes a course from the student's registered courses
     * and removes the student from the course's registered students
     *
     * @param course the course
     * @return true if successfully removed, otherwise false
     */
    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.remove(course);
        course.getRegisteredStudents().remove(this);

        return true;
    }

    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }

    public Student(String studentName, Gender gender,
                   Address address, Department department) {
        this.studentName = Util.toTitleCase(studentName);
        this.studentId = String.format("S%05d", nextId++);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    public String toSimplifiedString() {
        return studentId + ", " + studentName + ", "
                + department.getDepartmentName();
    }

    /**
     * Returns the student's information and registered courses
     * @return the student information as a string
     */
    @Override
    public String toString() {
        String courses = "";

        for (Course course : registeredCourses) {
            courses += course.getCourseId() + ", "
                    + course.getCourseName() + ", "
                    + course.getDepartment().getDepartmentName() + "\n";
        }

        return "Student ID: " + studentId +
                "\nStudent Name: " + studentName +
                "\nGender: " + gender +
                "\nAddress: " + address +
                "\nDepartment: " + department +
                "\nRegistered Courses:\n" + courses;
    }
}
