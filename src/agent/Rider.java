package agent;

import model.Order;
import vehicle.Vehicle;

public class Rider implements DeliveryAgent {
    private final String name;
    private Vehicle vehicle;       // 합성: 가진다

    public Rider(String name, Vehicle vehicle) {
        this.name = name;
        this.vehicle = vehicle;
    }

    public void changeVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    @Override
    public void deliver(Order order) {
        // vehicle.type() / vehicle.maxSpeed()에 따라 배달
    }
}