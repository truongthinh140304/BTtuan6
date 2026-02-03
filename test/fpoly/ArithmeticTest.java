package fpoly;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class ArithmeticTest {

    @Test(expected = ArithmeticException.class)
    public void testPrintMessage() {
        JunitMessage jm = new JunitMessage("Fpoly exception");
        jm.printMessage();
    }

    @Test
    public void testPrintHiMessage() {
        JunitMessage jm = new JunitMessage("Fpoly");
        assertEquals("Hi! Fpoly", jm.printHiMessage());
    }
}
