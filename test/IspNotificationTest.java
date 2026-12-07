import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class IspNotificationTest {
    private static int passed;

    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }

    private static boolean hasExactLine(String output, String expectedLine) {
        for (String line : output.split("\\R")) {
            if (line.equals(expectedLine)) {
                return true;
            }
        }
        return false;
    }

    private static String captureStdout(Runnable action) {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(buffer));
            action.run();
        } finally {
            System.setOut(originalOut);
        }
        return buffer.toString();
    }

    public static void main(String[] args) {
        OrderService service = new OrderService(new MemoryOrderRepository());

        long[] collected1 = new long[1];
        String out1 = captureStdout(() ->
            collected1[0] = service.processOrder(new Order("A01", 10000, "REGULAR"), new CreditCardPayment())
        );
        check("A01 regular immediate payment collects 9500", collected1[0] == 9500);
        check("A01 invoice is printed", hasExactLine(out1, "INVOICE A01 | total cents=9500 | collected cents=9500"));
        check("A01 email confirmation is printed", hasExactLine(out1, "EMAIL: Order confirmed: A01"));

        long[] collected2 = new long[1];
        String out2 = captureStdout(() ->
            collected2[0] = service.processOrder(new Order("A02", 20000, "PREMIUM"), new DeferredPayment())
        );
        check("A02 premium deferred payment collects 0", collected2[0] == 0);
        check("A02 invoice is printed", hasExactLine(out2, "INVOICE A02 | total cents=18000 | collected cents=0"));
        check("A02 email confirmation is printed", hasExactLine(out2, "EMAIL: Order confirmed: A02"));

        long[] collected3 = new long[1];
        String out3 = captureStdout(() ->
            collected3[0] = service.processOrder(new Order("A03", 10000, "VIP"), new CreditCardPayment())
        );
        check("A03 VIP immediate payment collects 8000", collected3[0] == 8000);
        check("A03 invoice is printed", hasExactLine(out3, "INVOICE A03 | total cents=8000 | collected cents=8000"));
        check("A03 email confirmation is printed", hasExactLine(out3, "EMAIL: Order confirmed: A03"));

        Object emailNotification = new EmailNotification();
        check(
            "EmailNotification implements EmailNotificationService",
            emailNotification instanceof EmailNotificationService
        );
        check(
            "EmailNotification does not implement SmsNotificationService",
            !(emailNotification instanceof SmsNotificationService)
        );
        check(
            "EmailNotification does not implement PushNotificationService",
            !(emailNotification instanceof PushNotificationService)
        );

        System.out.println("Passed: " + passed);
    }
}
