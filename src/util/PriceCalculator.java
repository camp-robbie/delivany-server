package util;

import model.Money;
import model.Order;
import policy.DiscountPolicy;

public class PriceCalculator {
    public Money calculate(Order order, DiscountPolicy policy) {
        return policy.apply(order.totalPrice());

//        Money price = order.totalPrice();
//        if (couponCode.equals("FIRST_ORDER")) {
//            return price.multiply(0.8);
//        } else if (couponCode.equals("RAINY_DAY")) {
//            return price.multiply(0.9);
//        } else if (couponCode.equals("LATE_NIGHT")) {
//            return price.multiply(0.85);
//        } else if (couponCode.equals("NEWBIE_3000")) {
//            return price.minus(Money.of(3000));
//        }
//        // … 26개 더
//        return price;
    }
}
