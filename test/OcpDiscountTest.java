public class OcpDiscountTest {
    private static int passed;

    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }

    public static void main(String[] args) {
        DiscountCalculator calculator = new DiscountCalculator();
        check("Regular discount", calculator.finalAmount(new Order("O1", 10000, "REGULAR")) == 9500);
        check("Premium discount", calculator.finalAmount(new Order("O2", 10000, "PREMIUM")) == 9000);
        check("Other customer has no discount", calculator.finalAmount(new Order("O3", 10000, "OTHER")) == 10000);
        check("VIP discount", calculator.finalAmount(new Order("O4", 10000, "VIP")) == 8000);

        calculator.registerPolicy("CUSTOM", totalCents -> totalCents - totalCents * 25 / 100);
        check("Dynamically registered discount", calculator.finalAmount(new Order("O5", 10000, "CUSTOM")) == 7500);
    }
}
