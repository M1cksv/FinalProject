import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StudentTest {

    Department department = new Department("Science");
    Student student = new Student("john SMITH",
            Student.Gender.MALE, null, department);
    Course course = new Course("Programming", 3, department);

    @Test
    public void testRegisterCourse() {
        Assertions.assertEquals(true, student.registerCourse(course));
        Assertions.assertEquals(false, student.registerCourse(course));
        Assertions.assertEquals(1, student.getRegisteredCourses().size());
        Assertions.assertEquals(1, course.getRegisteredStudents().size());
    }

    @Test
    public void testDropCourse() {
        student.registerCourse(course);

        Assertions.assertEquals(true, student.dropCourse(course));
        Assertions.assertEquals(false, student.dropCourse(course));
        Assertions.assertEquals(0, student.getRegisteredCourses().size());
        Assertions.assertEquals(0, course.getRegisteredStudents().size());
    }

    @Test
    public void testToSimplifiedString() {
        Assertions.assertEquals(student.getStudentId()
                + ", John Smith, Science", student.toSimplifiedString());
    }

    @Test
    public void testToString() {
        student.registerCourse(course);

        Assertions.assertEquals(true, student.toString().contains("John Smith"));
        Assertions.assertEquals(true, student.toString().contains("Programming"));
    }

    @Test
    public void testConstructor() {
        Student student2 = new Student("Bob Smith",
                Student.Gender.MALE, null, department);

        int id1 = Integer.parseInt(student.getStudentId().substring(1));
        int id2 = Integer.parseInt(student2.getStudentId().substring(1));

        Assertions.assertEquals(id1 + 1, id2);
        Assertions.assertEquals("John Smith", student.getStudentName());
    }


    @Test
    public void testSetStudentName() {
        student.setStudentName("bob SMITH");

        Assertions.assertEquals("Bob Smith", student.getStudentName());
    }
}