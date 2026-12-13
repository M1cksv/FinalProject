import org.example.Department;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DepartmentTest {

    @Test
    public void testDepartment_ValidName() {
        String input = "Science";
        boolean output = Department.isDepartmentNameValid(input);
        Assertions.assertEquals(true, output);
    }

    @Test
    public void testDepartment_WithSpaces() {
        String input = "Computer Science";
        boolean output = Department.isDepartmentNameValid(input);
        Assertions.assertEquals(true, output);
    }

    @Test
    public void testDepartment_WithNumbers() {
        String input = "Science123";
        boolean output = Department.isDepartmentNameValid(input);
        Assertions.assertEquals(false, output);
    }

    @Test
    public void testDepartment_WithSpecialCharacters() {
        String input = "Science@";
        boolean output = Department.isDepartmentNameValid(input);
        Assertions.assertEquals(false, output);
    }

    @Test
    public void testDepartment_EmptyName() {
        String input = "";
        boolean output = Department.isDepartmentNameValid(input);
        Assertions.assertEquals(false, output);
    }

    @Test
    public void testSetDepartmentName() {
        Department department = new Department("Science");

        department.setDepartmentName("computer SCIENCE");
        Assertions.assertEquals("Computer Science", department.getDepartmentName());

        department.setDepartmentName("Math123");
        Assertions.assertEquals("Computer Science", department.getDepartmentName());
    }

    @Test
    public void testInvalidConstructor() {
        Department department = new Department("Science123");

        Assertions.assertEquals(null, department.getDepartmentName());
        Assertions.assertEquals(null, department.getDepartmentId());
    }
}
