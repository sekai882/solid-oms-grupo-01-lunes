import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class DiscountCalculator {
    private final Map<String, DiscountPolicy> policies = new HashMap<>();
    private final DiscountPolicy defaultPolicy = new NoDiscountPolicy();

    public DiscountCalculator() {
        registerPolicy("REGULAR", new RegularDiscountPolicy());
        registerPolicy("PREMIUM", new PremiumDiscountPolicy());
        registerPolicy("VIP", new VipDiscountPolicy());
    }

    public void registerPolicy(String customerType, DiscountPolicy policy) {
        policies.put(
            Objects.requireNonNull(customerType, "customerType"),
            Objects.requireNonNull(policy, "policy")
        );
    }

    public long finalAmount(Order order) {
        return policies
            .getOrDefault(order.getCustomerType(), defaultPolicy)
            .calculateFinalAmount(order.getTotalCents());
    }
}
