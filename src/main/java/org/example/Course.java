package org.example;

import lombok.Getter;
import java.util.ArrayList;
import java.util.List;

@Getter
public class Course {
    private List<Student> registeredStudents = new ArrayList<>();
    private List<Assignment> assignments = new ArrayList<>();
}
