package com.pluralsight;

public class Main {
    public static void main(String[] args) {
        Moped slowRide = new Moped("Black", 2, 20, 5);

        slowRide.setColor("Red");
        slowRide.setFuelCapacity(5);

        Car car = new Car("Red", 5, 300, 60, "BMW", "x6");

    }

}
