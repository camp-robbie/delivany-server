package model;

public final class Money {
    private final long amount;
    private static final Money ZERO = new Money(0);

    public Money(long amount) {
        if (amount < 0) throw new IllegalArgumentException("금액은 0 이상");
        this.amount = amount;
    }

    public long amount() {
        return amount;
    }

    public static Money of(long amount) {
        return new Money(amount);
    }

    public static Money won(long amount) {
        return new Money(amount);
    }

    public static Money zero() {
        return ZERO;
    }

    public Money add(Money other) {
        return new Money(this.amount + other.amount);
    }

    public Money minus(Money other) {
        if (this.amount < other.amount) {
            throw new IllegalStateException("잔액 부족");
        }
        return new Money(this.amount - other.amount);
    }

    public Money multiply(double rate) {
        if (rate < 0) {
            throw new IllegalArgumentException("비율은 0 이상이어야 합니다");
        }
        return new Money(Math.round(this.amount * rate));
    }

    public boolean isLessThan(Money other) {
        return this.amount < other.amount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Money other)) return false;
        return amount == other.amount;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(amount);
    }
}