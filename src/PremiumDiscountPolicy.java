public class PremiumDiscountPolicy implements DiscountPolicy {
    @Override
    public long calculateFinalAmount(long totalCents) {
        return totalCents - totalCents * 10 / 100;
    }
}
