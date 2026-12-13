package org.example;

public class Truck implements Vehicle {

    private String type;
    private int week;

    public Truck(String type, int week) {
        this.type = type;
        this.week = week;
    }

    @Override
    public double calculateRentalCost() {
        return week * 500;
    }

    @Override
    public void displayDetails() {

        System.out.println(" TRUCK TYPE " + type);

        System.out.println(" RATE  500 ");

        System.out.println(" COST " + calculateRentalCost());

    }
}
