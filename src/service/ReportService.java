package service;

import model.Item;
import model.Order;
import model.OrderStatus;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ReportService {
    public Map<String, Long> categorySales(List<Order> orders) {

        // 주문 리스트를 카테고리별 매출 합계 Map으로 집계한다.
        Map<String, Long> categorySales = orders.stream()                 // ① 생성: List<Order> → Stream<Order>
                .filter(o -> o.status() == OrderStatus.COMPLETED)             // ② 중간: 완료된 주문만 통과
                .flatMap(o -> o.items().stream())                             // ② 중간: 주문(Order) → 상품(Item) 단위로 평탄화
                .filter(i -> i.category() != null)                            // ② 중간: 카테고리 없는 상품 제외 (NPE 방어)
                .collect(Collectors.groupingBy(                               // ③ 최종: 카테고리를 키로 그룹화
                        Item::category,                                           //    - 키 추출기: item.category()
                        Collectors.summingLong(Item::price)                       //    - 다운스트림: 같은 카테고리 안에서 price 합산
                ));
// 결과: { "한식" -> 45000, "중식" -> 32000, ... } 형태의 Map

        Map<String, Long> result = new HashMap<>();
        for (Order order : orders) {
            if (order.status() == OrderStatus.COMPLETED) {
                for (Item item : order.items()) {
                    if (item.category() != null) {
                        long current = result.getOrDefault(item.category(), 0L);
                        result.put(item.category(), current + item.price());
                    }
                }
            }
        }
        return result;
    }
}