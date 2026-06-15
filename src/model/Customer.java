package model;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String name;
    private Money money;
    private final Orders orders;

    public Customer(String name, Money money) {
        this.name = name;
        this.money = money;
        this.orders = new Orders();
    }

    public void place(Order order) {
        orders.add(order);            // 검증은 Orders가 한다
    }

    // 결제, 지갑 관리
    public void pay(Money amount) {
        this.money = this.money.minus(amount);   // 새 Money 객체로 교체
    }

    public List<Order> getOrders() {
        return orders.snapshot();       // 이미 불변이라 그대로 반환해도 안전
    }
}
