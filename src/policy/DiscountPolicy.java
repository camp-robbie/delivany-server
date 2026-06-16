package policy;

import model.Money;

@FunctionalInterface
public interface DiscountPolicy {
    Money apply(Money price);
//    Money accept(int price);
}
