package util;

import model.Order;
import model.OrderStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class OrderFilter {

    public static <T> List<T> filter(List<T> items, Predicate<T> condition) {
        List<T> result = new ArrayList<>();
        for (T item : items) {
            if (condition.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    public static List<Order> filterCompletedOrders(List<Order> orders) {
        List<Order> result = new ArrayList<>();
        for (Order o : orders) {
            if (o.status() == OrderStatus.COMPLETED) {
                result.add(o);
            }
        }
        return result;
    }

    public static List<Order> filterTodayOrders(List<Order> orders) {
        // … 위와 똑같지만 조건만 다름
        return null;
    }

    public static List<Order> filterExpensiveOrders(List<Order> orders) {
        // … 또 똑같음
        return null;
    }
}
