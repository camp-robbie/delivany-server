package model;

import java.util.List;

public class Customer {
    private String name;
    private Money money;
    private final List<Order> orders;

    public Customer(String name, Money money, List<Order> orders) {
        this.name = name;
        this.money = money;
        this.orders = List.copyOf(orders); // 불변 복사본 (null도 거부)
    }

    // 결제, 지갑 관리
    public void pay(Money amount) {
        this.money = this.money.minus(amount);   // 새 Money 객체로 교체
    }

    public List<Order> getOrders() {
        return orders;       // 이미 불변이라 그대로 반환해도 안전
    }
}
