package fpoly;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ErrorCollector;

import static org.junit.Assert.assertTrue;

public class ErrorCollectorExample {

    @Rule
    public ErrorCollector collector = new ErrorCollector();

    @Test
    public void example() {
        // thu thập lỗi thủ công
        collector.addError(new Throwable("There is an error in first line"));
        collector.addError(new Throwable("There is an error in second line"));

        System.out.println("Hello");

        // thu thập lỗi từ assert bị fail (nhưng không dừng test)
        try {
            assertTrue("A".equals("B"));
        } catch (Throwable t) {
            collector.addError(t);
        }

        System.out.println("World!!!");
    }
}
