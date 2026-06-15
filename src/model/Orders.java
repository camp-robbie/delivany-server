package model;

import java.util.ArrayList;
import java.util.List;

public class Orders {
    private static final int MAX_CONCURRENT = 5;
    private final List<Order> orders;

    public Orders() {
        this.orders = new ArrayList<>();
    }

    public void add(Order order) {
        if (orders.size() >= MAX_CONCURRENT) {
            throw new IllegalStateException("동시 주문 한도 초과");
        }
        orders.add(order);
    }

    public Money totalSpent() {
        Money sum = Money.zero();
        for (Order o : orders) {
            sum = sum.add(o.totalPrice());
        }
        return sum;
    }

    public List<Order> snapshot() {
        return List.copyOf(orders);   // 호출 시점의 불변 스냅샷
    }
}
