package com.pluralsight;

public class Car extends Vehicle {

    private String make;
    private String model;

    public Car(String color, int numberOfPassengers, int cargoCapacity, int fuelCapacity, String make, String model) {
        super(color, numberOfPassengers,cargoCapacity, fuelCapacity);
        this.make = make;
        this.model = model;
    }
}