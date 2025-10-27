package com.pluralsight;

public class Main {
    public static void main(String[] args) {
        Moped slowRide = new Moped();
        slowRide.setColor("Red");
        slowRide.setModel("test");
        System.out.println(slowRide.getColor() + " " + slowRide.getModel());
        SemiTruck truck = new SemiTruck();
        Car car = new Car();
        Hovercraft hc = new Hovercraft();
        truck.setColor("White");
        System.out.println(truck.getColor());
        car.setFuelCapacity(1000);
        System.out.println(car.getFuelCapacity());
        hc.setTopSpeed(23);
        System.out.println(hc.getTopSpeed());
    }
}
