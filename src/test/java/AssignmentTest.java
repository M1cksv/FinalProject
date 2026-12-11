import org.example.Assignment;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AssignmentTest {

    @Test
    public void testCalcAssignmentAvg() {
        Assignment assignment = new Assignment("Assignment01", 100);

        Assertions.assertEquals(0.0, assignment.calcAssignmentAvg());

        assignment.getScores().add(80);
        assignment.getScores().add(90);
        assignment.getScores().add(100);
        assignment.getScores().add(null);

        Assertions.assertEquals(90.0, assignment.calcAssignmentAvg());
    }

    @Test
    public void testToString() {
        Assignment assignment = new Assignment("Assignment01", 25);

        String output = assignment.toString();

        Assertions.assertEquals(true, output.contains(assignment.getAssignmentId()));
        Assertions.assertEquals(true, output.contains("Assignment01"));
        Assertions.assertEquals(true, output.contains("25.0"));
    }
}