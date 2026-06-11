package model;

public class Customer {
    private String name;
    private int money;

    public Customer(String name, int money) {
        this.name = name;
        this.money = money;
    }

    // 결제, 지갑 관리
    public void pay(int amount) {
        if (money < amount) {
            throw new IllegalArgumentException("잔액이 부족하다.");
        }
        money -= amount;
    }
}
