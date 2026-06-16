package policy;

import model.Money;

public class LateNightDiscount implements DiscountPolicy {
    @Override
    public Money apply(Money price) {
        return price.multiply(0.85);
    }
}
