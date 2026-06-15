package model;

public enum OrderStatus {
    RECEIVED {
        @Override public OrderStatus next() { return COOKING; }
    },
    COOKING {
        @Override public OrderStatus next() { return DELIVERING; }
    },
    DELIVERING {
        @Override public OrderStatus next() { return COMPLETED; }
    },
    COMPLETED {
        @Override public OrderStatus next() {
            throw new IllegalStateException("이미 완료된 주문입니다");
        }
    },
    CANCELLED {
        @Override public OrderStatus next() {
            throw new IllegalStateException("취소된 주문은 진행할 수 없습니다");
        }
    };

    public abstract OrderStatus next();
}