public class LspPaymentTest {
    private static int passed;

    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }

    private static boolean throwsIllegalArgumentForNegativeAmount(Payment payment) {
        try {
            payment.pay(-1);
            return false;
        } catch (IllegalArgumentException expected) {
            return true;
        }
    }

    public static void main(String[] args) {
        OrderService service = new OrderService(new MemoryOrderRepository());

        Order immediateOrder = new Order("L1", 10000, "OTHER");
        long immediateCollected = service.processOrder(immediateOrder, new CreditCardPayment());
        check("Immediate payment collects full amount", immediateCollected == 10000);
        check("Immediate order is stored and retrievable", service.findOrder("L1") == immediateOrder);

        Order deferredOrder = new Order("L2", 10000, "OTHER");
        long deferredCollected = service.processOrder(deferredOrder, new DeferredPayment());
        check("Deferred payment collects zero immediately", deferredCollected == 0);
        check("Deferred order is stored and retrievable", service.findOrder("L2") == deferredOrder);

        long amount = 10000;
        Payment[] payments = { new CreditCardPayment(), new DeferredPayment() };
        for (Payment payment : payments) {
            long collected = payment.pay(amount);
            check(
                "Polymorphic payment fulfills postcondition (" + payment.getClass().getSimpleName() + ")",
                collected >= 0 && collected <= amount
            );
            check(
                "Negative amount throws IllegalArgumentException (" + payment.getClass().getSimpleName() + ")",
                throwsIllegalArgumentForNegativeAmount(payment)
            );
        }

        System.out.println("Passed: " + passed);
    }
}
