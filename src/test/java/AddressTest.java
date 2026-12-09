
import org.example.Address;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

    public class AddressTest {

        @Test
        public void testPostalCode_ValidPostalCode() {
            String input = "A1B2C3";
            boolean output = Address.isPostalCodeValid(input);
            Assertions.assertEquals(true, output);
        }

        @Test
        public void testPostalCode_AllNumbers() {
            String input = "123456";
            boolean output = Address.isPostalCodeValid(input);
            Assertions.assertEquals(false, output);
        }

        @Test
        public void testPostalCode_AllCharacters() {
            String input = "ABCDEF";
            boolean output = Address.isPostalCodeValid(input);
            Assertions.assertEquals(false, output);
        }

        @Test
        public void testPostalCode_TooShort() {
            String input = "A1B2";
            boolean output = Address.isPostalCodeValid(input);
            Assertions.assertEquals(false, output);
        }

    }

