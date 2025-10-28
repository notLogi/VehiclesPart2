package com.pluralsight;

public class Main {
    public static void main(String[] args) {
        Moped slowRide = new Moped("Tesla", "Blue", 120, 30, 1, 3, 5000);
        slowRide.setColor("Red");
        slowRide.setModel("test");
        System.out.println(slowRide.getColor() + " " + slowRide.getModel());
        System.out.println(slowRide.toString());
        SemiTruck truck = new SemiTruck("Tesla", "Blue", 120, 30, 1, 3, 2);
        Car car = new Car("Tesla", "Blue", 120, 30, 1, 3, 4);
        Hovercraft hc = new Hovercraft("Tesla", "Blue", 120, 30, 1, 3, 300);
        truck.setColor("White");
        System.out.println(truck.getColor());
        car.setFuelCapacity(1000);
        System.out.println(car.getFuelCapacity());
        hc.setTopSpeed(23);
        System.out.println(hc.getTopSpeed());
    }
}
