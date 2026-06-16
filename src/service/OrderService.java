package service;

import agent.DeliveryAgent;
import agent.Rider;
import model.*;
import vehicle.Motorcycle;

import java.time.LocalDateTime;
import java.util.List;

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
        Order order =  Order.standard(customer, store, quantity, List.of(new Item("전자제품", 10000L)),new Rider("김", new Motorcycle()), LocalDateTime.now());
        agent.deliver(order); // 배달해줘
    }
}
