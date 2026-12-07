public class DeferredPayment extends Payment {
    @Override
    public long pay(long amountCents) {
        if (amountCents < 0) {
            throw new IllegalArgumentException("Amount must be non-negative: " + amountCents);
        }
        return 0L;
    }
}
