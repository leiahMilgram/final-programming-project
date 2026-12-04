import org.example.util.Util;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UtilTest {
    @Test
    public void testNormalString() {
        assertEquals("Bob The Builder", Util.toTitleCase("bob the builder"));
    }

    @Test
    public void testEmptyString() {
        assertEquals("", Util.toTitleCase(""));
    }

    @Test
    public void testMixedUpperAndLowerCase() {
        assertEquals("Bob The Builder", Util.toTitleCase("BoB tHe BuIlDEr"));
    }
}
