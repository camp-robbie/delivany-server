package service;

import agent.DeliveryAgent;
import model.Customer;
import model.Money;
import model.Order;
import model.Store;

public class OrderService {

    private final DeliveryAgent agent; // 생성자를 통해 의존성을 주입!

    public OrderService(DeliveryAgent agent) {
        this.agent = agent;
    }

    public void order(Customer customer, Store store, int quantity) {
        // 객체의 협력
        store.reduceStock(quantity);

        Money total = store.priceOf(quantity);
        customer.pay(total);

        // 이후 주문 및 배송 등 200줄
        Order order =  Order.standard(customer, store, quantity);
        agent.deliver(order); // 배달해줘
    }
}
