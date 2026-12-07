public class DipRepositoryTest {
    private static int passed;

    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }

    private static boolean rejectsNullRepository() {
        try {
            new OrderService(null);
            return false;
        } catch (NullPointerException | IllegalArgumentException expected) {
            return true;
        }
    }

    public static void main(String[] args) {
        OrderService memoryService = new OrderService(new MemoryOrderRepository());
        Order memoryOrder = new Order("D1", 10000, "REGULAR");
        long memoryCollected = memoryService.processOrder(memoryOrder, new CreditCardPayment());
        check("MemoryOrderRepository processes and collects regular order", memoryCollected == 9500);
        check("MemoryOrderRepository stores and finds order", memoryService.findOrder("D1") == memoryOrder);
        check("MemoryOrderRepository returns null for unknown order", memoryService.findOrder("NO-EXISTE") == null);

        OrderService listService = new OrderService(new ListOrderRepository());
        Order vipOrder = new Order("D2", 10000, "VIP");
        long vipCollected = listService.processOrder(vipOrder, new CreditCardPayment());
        check("ListOrderRepository processes and collects VIP order", vipCollected == 8000);
        check("ListOrderRepository stores and finds VIP order", listService.findOrder("D2") == vipOrder);

        Order deferredOrder = new Order("D3", 20000, "PREMIUM");
        long deferredCollected = listService.processOrder(deferredOrder, new DeferredPayment());
        check("ListOrderRepository processes deferred order with zero collected", deferredCollected == 0);
        check("ListOrderRepository stores and finds deferred order", listService.findOrder("D3") == deferredOrder);
        check("ListOrderRepository returns null for unknown order", listService.findOrder("NO-EXISTE") == null);

        Order updatedVipOrder = new Order("D2", 15000, "VIP");
        listService.processOrder(updatedVipOrder, new CreditCardPayment());
        check("ListOrderRepository replaces existing order with same id", listService.findOrder("D2") == updatedVipOrder);

        check("OrderService constructor rejects null repository", rejectsNullRepository());

        System.out.println("Passed: " + passed);
    }
}
