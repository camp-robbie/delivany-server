public class OrderService {
    public void order(Customer customer, Store store, int quantity, DeliveryAgent agent) {
        // 객체의 협력
        store.reduceStock(quantity);

        int total = store.priceOf(quantity);
        customer.pay(total);

        // 이후 주문 및 배송 등 200줄
        Order order = new Order(customer, store, quantity);
        agent.deliver(order); // 배달해줘
    }
}
