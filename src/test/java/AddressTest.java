import org.example.Address;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AddressTest {

    //isPostalCodeValid
    @Test
    void isPostalCodeValid_normalCase() {
        String postalCode = "A1B2C3";
        boolean expected = true;
        boolean actual = Address.isPostalCodeValid("A1B2C3");

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void isPostalCodeValid_returnFalse() {
        String postalCode = "AFB2C3";
        boolean expected = false;
        boolean actual = Address.isPostalCodeValid("AFB2C3");

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void isPostalCodeValid_emptyString() {
        String postalCode = " ";
        boolean expected = false;
        boolean actual = Address.isPostalCodeValid(" ");

        Assertions.assertEquals(expected, actual);
    }

    //the constructor

    @Test
    void addressConstructor_validPostalCode() {
        Address address = new Address(12, "Main St", "Montreal", Address.Province.QC, "a1b2c3");

        Assertions.assertEquals(12, address.getStreetNo());
        Assertions.assertEquals("Main St", address.getStreet());
        Assertions.assertEquals("Montreal", address.getCity());
        Assertions.assertEquals(Address.Province.QC, address.getProvince());
        Assertions.assertEquals("A1B2C3", address.getPostalCode());
    }

    @Test
    void addressConstructor_invalidPostalCode() {
        Address address = new Address(12, "Main St", "Montreal", Address.Province.QC, "12345");

        Assertions.assertNull(address.getStreet());
        Assertions.assertNull(address.getCity());
        Assertions.assertNull(address.getProvince());
        Assertions.assertNull(address.getPostalCode());
    }

    //set postal code

    @Test
    void setPostalCode_validPostalCode() {
        Address address = new Address(12, "Main St", "Montreal", Address.Province.QC, "A1B2C3");

        address.setPostalCode("h3z4k5");

        Assertions.assertEquals("H3Z4K5", address.getPostalCode());
    }

    @Test
    void setPostalCode_invalidPostalCode() {
        Address address = new Address(12, "Main St", "Montreal", Address.Province.QC, "A1B2C3");

        address.setPostalCode("12345");

        Assertions.assertEquals("A1B2C3", address.getPostalCode());
    }
}
