import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import util.Util;

public class UtilTest {

    @Test
    public void testUtil_Lowercase() {
        String input = "computer science";
        String output = Util.toTitleCase(input);

        Assertions.assertEquals("Computer Science", output);
    }

    @Test
    public void testUtil_Uppercase() {
        String input = "COMPUTER SCIENCE";
        String output = Util.toTitleCase(input);

        Assertions.assertEquals("Computer Science", output);
    }

    @Test
    public void testUtil_MixedCase() {
        String input = "cOmPuteR sCience";
        String output = Util.toTitleCase(input);

        Assertions.assertEquals("Computer Science", output);
    }

    @Test
    public void testUtil_SingleWord() {
        String input = "programming";
        String output = Util.toTitleCase(input);

        Assertions.assertEquals("Programming", output);
    }
}