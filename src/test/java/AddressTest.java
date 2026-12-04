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
    void isPostalValid_emptyString() {
        String postalCode = " ";
        boolean expected = false;
        boolean actual = Address.isPostalCodeValid(" ");

        Assertions.assertEquals(expected, actual);
    }
}
