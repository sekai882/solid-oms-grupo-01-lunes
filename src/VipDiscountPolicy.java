public class VipDiscountPolicy implements DiscountPolicy {
    @Override
    public long calculateFinalAmount(long totalCents) {
        return totalCents - totalCents * 20 / 100;
    }
}
