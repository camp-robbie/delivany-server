package context;

import agent.Drone;
import agent.Rider;
import agent.Robot;
import service.OrderService;

public class DeliveryContext {

    // 도심을 배송 : 라이더 주입
    public static OrderService urbanCenter() {
        return new OrderService(new Rider());
    }

    // 하늘 배송 : 드론 주입
    public static OrderService skyZone() {
        return new OrderService(new Drone());
    }

    // 산업단지 배송 : 로봇 주입
    public static OrderService industrialPark() {
        return new OrderService(new Robot());
    }

}
