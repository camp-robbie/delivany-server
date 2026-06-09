public class OrderService {
    public void order(Customer customer, Store store, int quantity) {
        // 가게의 재고를 확인
        if (store.stock < quantity) {
            System.out.println("재고 부족");
            return;
        }

        // 고객의 지갑을 확인
        int total = store.pricePerItem * quantity;
        if(customer.money < total) {
            System.out.println("잔액 부족");
            return;
        }

        // 가게 재고 차감 및 고객 잔액 차감
        store.stock -= quantity;
        customer.money -= total;

        // 이후 주문 및 배송 등 200줄
    }
}
