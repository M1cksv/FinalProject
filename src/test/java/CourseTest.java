import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CourseTest {

    Department department = new Department("Science");
    Course course = new Course("Programming", 3, department);
    Student student = new Student("John Smith",
            Student.Gender.MALE, null, department);

    @Test
    public void testIsAssignmentWeightValid() {
        course.addAssignment("Assignment", 40);
        Assertions.assertEquals(false, course.isAssignmentWeightValid());

        course.addAssignment("Exam", 60);
        Assertions.assertEquals(true, course.isAssignmentWeightValid());
    }

    @Test
    public void testRegisterStudent() {
        Assertions.assertEquals(true, course.registerStudent(student));
        Assertions.assertEquals(false, course.registerStudent(student));
        Assertions.assertEquals(1, course.getRegisteredStudents().size());
    }

    @Test
    public void testAddAssignment() {
        course.registerStudent(student);

        Assertions.assertEquals(true, course.addAssignment("Exam", 100));
        Assertions.assertEquals(1, course.getAssignments().size());
        Assertions.assertEquals(null, course.getAssignments().get(0).getScores().get(0));
    }

    @Test
    public void testCalcStudentsAverage() {
        course.addAssignment("Assignment", 40);
        course.addAssignment("Exam", 60);
        course.registerStudent(student);

        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);

        Assertions.assertEquals(86, course.calcStudentsAverage()[0]);
    }

    @Test
    public void testToSimplifiedString() {
        Assertions.assertEquals(course.getCourseId() + ", Programming, 3.0, Science", course.toSimplifiedString());
    }

    @Test
    public void testToString() {
        Assertions.assertEquals(true, course.toString().contains("Programming"));
        Assertions.assertEquals(true, course.toString().contains("Science"));
    }

    @Test
    public void testConstructor() {
        Course course2 = new Course("discrete MATH", 3, department);
        Assertions.assertEquals("Discrete Math", course2.getCourseName());

        int id1 = Integer.parseInt(course.getCourseId().split("-")[2]);
        int id2 = Integer.parseInt(course2.getCourseId().split("-")[2]);

        Assertions.assertEquals(id1 + 1, id2);
    }

    @Test
    public void testSetCourseName() {
        course.setCourseName("discrete MATH");

        Assertions.assertEquals("Discrete Math", course.getCourseName());
    }
}