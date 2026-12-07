public class NoDiscountPolicy implements DiscountPolicy {
    @Override
    public long calculateFinalAmount(long totalCents) {
        return totalCents;
    }
}
