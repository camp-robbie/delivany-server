import context.DeliveryContext;
import model.Customer;
import model.Item;
import model.Money;
import model.Store;
import policy.DiscountPolicy;
import service.OrderService;
import util.OrderFilter;
import vehicle.Motorcycle;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        Customer customer = new Customer("고객님", new Money(100000));

        Store bbq = new Store("BBQ", 10, new Money(25000));
        OrderService urban = DeliveryContext.urbanCenter(new Motorcycle());
        urban .order(customer, bbq, 3);

        Store cafe = new Store("CafeDrone", 8, new Money(5000));
        OrderService sky = DeliveryContext.skyZone();
        sky.order(customer, cafe, 4);

        DiscountPolicy policy = price -> price.multiply(0.7);


        Money apply = policy.apply(new Money(5000));
        System.out.println("apply = " + apply.amount());


        Consumer<String> printer = System.out::println;
        printer.accept("최원빈");
    }
}
