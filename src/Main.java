public class Main {
    public static void main(String[] args) {
        OrderService orderService = new OrderService();

        Customer customer = new Customer("고객님", 100000);

        Store bbq = new Store("BBQ", 10, 25000);
        DeliveryAgent agent = new Rider();
        orderService.order(customer, bbq, 3, agent);

        Store cafe = new Store("CafeDrone", 8, 5000);
        DeliveryAgent agent2 = new Drone();
        orderService.order(customer, cafe, 6, agent2);


    }
}
