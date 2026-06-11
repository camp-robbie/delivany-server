package model;

public class Order {
    private final Customer customer;
    private final Store store;
    private final int quantity;

    public Order(Customer customer, Store store, int quantity) {
        if(customer == null || store == null) {
            throw new IllegalArgumentException("주문을 하려면 가게와 고객 정보가 필요합니다.");
        }
        if(quantity <= 0) {
            throw new IllegalArgumentException("주문 수량은 1이상이어야합니다.");
        }
        this.customer = customer;
        this.store = store;
        this.quantity = quantity;
    }
}
