package model;

// 일꾼
public class Store {
    private final String name;
    private int stock;
    private final Money pricePerItem;

    public Store(String name, int stock, Money pricePerItem) {
        if (stock < 0) {
            throw new IllegalArgumentException("초기 재고는 0 이상이어야 합니다.");
        }
        this.name = name;
        this.stock = stock;
        this.pricePerItem = pricePerItem;
    }

    public static Store of(String name, int initialStock, Money pricePerItem) {
        return new Store(name, initialStock, pricePerItem);
    }

    public static Store empty(String name, Money pricePerItem) {
        return new Store(name, 0, pricePerItem);    // 재고 0으로 시작
    }

    // 재고 차감
    public void reduceStock(int quantity) {
        // 재고가 0아래로 떨어지는 상황까지 검증하는 책임
        if (stock < quantity) {
            throw new IllegalArgumentException("재고가 부족합니다.");
        }
        this.stock -= quantity; // 재고를 차감하는 책임
    }

    // 주문 총 금액 계산
    public Money priceOf(int quantity) {
        return new Money(pricePerItem.amount() * quantity);
    }

}
