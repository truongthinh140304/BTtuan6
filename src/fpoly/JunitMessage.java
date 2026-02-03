package fpoly;

public class JunitMessage {
    private String message;

    public JunitMessage(String message) {
        this.message = message;
    }

    public void printMessage() {
        System.out.println(message);
        int x = 1 / 0; // gây ArithmeticException
    }

    public String printHiMessage() {
        message = "Hi! " + message;
        return message;
    }
}
