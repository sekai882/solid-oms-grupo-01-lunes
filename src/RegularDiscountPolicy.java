public class RegularDiscountPolicy implements DiscountPolicy {
    @Override
    public long calculateFinalAmount(long totalCents) {
        return totalCents - totalCents * 5 / 100;
    }
}
