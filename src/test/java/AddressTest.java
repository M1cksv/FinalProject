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

    @Test
    public void testInvalidConstructor() {
        Address address = new Address(123, "Main Street", "Montreal", Address.Province.QC, "ABC123");

        Assertions.assertEquals(0, address.getStreetNo());
        Assertions.assertEquals(null, address.getStreet());
        Assertions.assertEquals(null, address.getCity());
        Assertions.assertEquals(null, address.getProvince());
        Assertions.assertEquals(null, address.getPostalCode());
    }

    @Test
    public void testValidConstructor() {
        Address address = new Address(123, "Main Street", "Montreal",
                Address.Province.QC, "a1b2c3");

        Assertions.assertEquals(123, address.getStreetNo());
        Assertions.assertEquals("Main Street", address.getStreet());
        Assertions.assertEquals("Montreal", address.getCity());
        Assertions.assertEquals(Address.Province.QC, address.getProvince());
        Assertions.assertEquals("A1B2C3", address.getPostalCode());
    }


    @Test
    public void testSetPostalCode() {
        Address address = new Address(123, "Main Street", "Montreal", Address.Province.QC, "A1B2C3");

        address.setPostalCode("d4e5f6");
        Assertions.assertEquals("D4E5F6", address.getPostalCode());

        address.setPostalCode("ABC123");
        Assertions.assertEquals("D4E5F6", address.getPostalCode());
    }
}

