package testNGTests;

public class Log4j2ConsoleTest {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(Log4j2ConsoleTest.class);
    public static void main(String[] args) {
        log.info("[Log4j2ConsoleTest] This is a test INFO log from main method.");
        log.warn("[Log4j2ConsoleTest] This is a test WARN log from main method.");
        log.error("[Log4j2ConsoleTest] This is a test ERROR log from main method.");
        System.out.println("[Log4j2ConsoleTest] This is a System.out.println statement.");
    }
}
