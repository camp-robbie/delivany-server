package policy;

import model.Money;

public class FirstOrderDiscount implements DiscountPolicy{
    @Override
    public Money apply(Money price) {
        return price.multiply(0.8);
    }
}
