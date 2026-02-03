package fpoly;

import org.junit.Test;

public class PersonTest {

    @Test(expected = IllegalArgumentException.class)
    public void testAgeInvalid_expected() {
        new Person("Fpoly", -1);
    }
}
