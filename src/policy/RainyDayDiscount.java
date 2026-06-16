package policy;

import model.Money;

public class RainyDayDiscount implements DiscountPolicy {
    @Override
    public Money apply(Money price) {
        return price.multiply(0.9);
    }
}
