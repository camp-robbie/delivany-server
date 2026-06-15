import context.DeliveryContext;
import model.Customer;
import model.Money;
import model.Store;
import service.OrderService;
import vehicle.Motorcycle;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Customer customer = new Customer("고객님", new Money(100000), new ArrayList<>());

        Store bbq = new Store("BBQ", 10, new Money(25000));
        OrderService urban = DeliveryContext.urbanCenter(new Motorcycle());
        urban .order(customer, bbq, 3);

        Store cafe = new Store("CafeDrone", 8, new Money(5000));
        OrderService sky = DeliveryContext.skyZone();
        sky.order(customer, cafe, 4);
    }
}
