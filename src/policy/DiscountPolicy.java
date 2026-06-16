package policy;

import model.Money;

public interface DiscountPolicy {
    Money apply(Money price);
}
