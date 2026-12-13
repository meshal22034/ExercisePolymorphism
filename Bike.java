package org.example;

public class Bike implements Vehicle {

    private String brand;
    private int hour;

    public Bike(String brand, int hour) {
        this.brand = brand;
        this.hour = hour;
    }

    @Override
    public double calculateRentalCost() {
        return hour * 10;
    }

    @Override
    public void displayDetails() {

        System.out.println(" BIKE BRAND " + brand);

        System.out.println(" RATE 10 ");

        System.out.println(" COST " + calculateRentalCost());

    }
}
