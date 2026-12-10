import org.example.Assignment;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AssignmentTest {

    @Test
    public void testAssignment_CalculateAverage() {
        Assignment assignment = new Assignment();

        assignment.getScores().add(80);
        assignment.getScores().add(90);
        assignment.getScores().add(70);

        double output = assignment.calcAssignmentAvg();

        Assertions.assertEquals(80.0, output);
    }

    @Test
    public void testAssignment_EmptyScores() {
        Assignment assignment = new Assignment();

        double output = assignment.calcAssignmentAvg();

        Assertions.assertEquals(0.0, output);
    }

    @Test
    public void testAssignment_GenerateRandomScore() {
        Assignment assignment = new Assignment();

        assignment.getScores().add(null);
        assignment.getScores().add(null);
        assignment.getScores().add(null);

        assignment.generateRandomScore();

        Assertions.assertEquals(true, assignment.getScores().get(0) >= 0
                && assignment.getScores().get(0) <= 100);

        Assertions.assertEquals(true, assignment.getScores().get(1) >= 0
                && assignment.getScores().get(1) <= 100);

        Assertions.assertEquals(true, assignment.getScores().get(2) >= 0
                && assignment.getScores().get(2) <= 100);
    }
}
