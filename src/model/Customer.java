package model;

public class Customer {
    private String name;
    private Money money;

    public Customer(String name, Money money) {
        this.name = name;
        this.money = money;
    }

    // 결제, 지갑 관리
    public void pay(Money amount) {
        this.money = this.money.minus(amount);   // 새 Money 객체로 교체
    }
}
