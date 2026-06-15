package model;

public class Order {
    private final Customer customer;
    private final Store store;
    private final int quantity;

    private final boolean express;  // 급송 여부 추가

    private Order(Customer customer, Store store, int quantity, boolean express) {
        if (customer == null || store == null) {
            throw new IllegalArgumentException("주문에는 고객과 가게가 필요합니다");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("주문 수량은 1 이상");
        }
        this.customer = customer;
        this.store = store;
        this.quantity = quantity;
        this.express = express;
    }

    public static Order express(Customer customer, Store store, int quantity) {
        return new Order(customer, store, quantity, true);
    }

    public static Order standard(Customer customer, Store store, int quantity) {
        return new Order(customer, store, quantity, false);
    }

    public Money totalPrice() {
        return store.priceOf(this.quantity);
    }
}
