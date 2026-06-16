package model;

import agent.Rider;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

public class Order {
    // 엔터티 식별자 (간단한 인메모리 시퀀스)
    private static final AtomicLong SEQ = new AtomicLong(0);

    private final Long id;
    private final Customer customer;
    private final Store store;
    private final int quantity;

    private final boolean express;  // 급송 여부 추가

    private OrderStatus status;

    private final List<Item> items;
    private final Rider rider;
    private final LocalDateTime placedAt;

    private Order(Customer customer, Store store, int quantity, boolean express, List<Item> items, Rider rider, LocalDateTime placedAt) {
        if (customer == null || store == null) {
            throw new IllegalArgumentException("주문에는 고객과 가게가 필요합니다");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("주문 수량은 1 이상");
        }
        this.id = SEQ.incrementAndGet();   // 1, 2, 3, ... 순서대로 증가
        this.customer = customer;
        this.store = store;
        this.quantity = quantity;
        this.express = express;
        this.status = OrderStatus.RECEIVED;
        this.items = items;
        this.rider = rider;
        this.placedAt = placedAt;
    }

    public static Order express(Customer customer, Store store, int quantity, List<Item> items, Rider rider, LocalDateTime placedAt) {
        return new Order(customer, store, quantity, true, items, rider, placedAt);
    }

    public static Order standard(Customer customer, Store store, int quantity, List<Item> items, Rider rider, LocalDateTime placedAt) {
        return new Order(customer, store, quantity, false, items, rider, placedAt);
    }

    public List<Item> items() {
        return List.copyOf(items);
    }

    public LocalDateTime placedAt() {
        return placedAt;
    }

    public Rider rider() {
        return rider;
    }

    // 대표 카테고리: 첫 상품의 카테고리를 쓴다
    public String category() {
        return items.isEmpty() ? null : items.get(0).category();
    }

    public boolean isToday() {
        return placedAt.toLocalDate().equals(LocalDate.now());
    }

    public void advance() {
        this.status = status.next();   // 다음 상태는 status 스스로가 안다
    }

    public OrderStatus status() {
        return status;
    }

    public Money totalPrice() {
        return store.priceOf(this.quantity);
    }
}
