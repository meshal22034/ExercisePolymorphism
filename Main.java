package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static void main() {

        Scanner sc = new Scanner(System.in);

        ArrayList<Vehicle> rentedVehicles = new ArrayList<>();

        while (true) {

            System.out.println("\nVehicle Rental System");
            System.out.println("1- Rent a Car ");
            System.out.println("2- Rent a Bike ");
            System.out.println("3- Rent a Truck ");
            System.out.println("4- View Rented Vehicles ");
            System.out.println("5- Exit ");
            System.out.print(" ENTER  CHOICE ");

            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {

                case 1:
                    System.out.print("Enter Car Model ");
                    String model = sc.nextLine();

                    System.out.print("Enter Rental Days ");
                    int days = sc.nextInt();
                    sc.nextLine();

                    Car car = new Car(model, days);

                    rentedVehicles.add(car);

                    System.out.println("Rental Details ");
                    car.displayDetails();
                    break;

                case 2:
                    System.out.print("Enter Bike Brand ");
                    String brand = sc.nextLine();

                    System.out.print("Enter Rental Hours ");
                    int hour = sc.nextInt();
                    sc.nextLine();

                    Bike bike = new Bike(brand, hour);

                    rentedVehicles.add(bike);

                    System.out.println("Rental Details ");
                    bike.displayDetails();
                    break;

                case 3:
                    System.out.print("Enter Truck Type ");
                    String type = sc.nextLine();

                    System.out.print("Enter Rental Weeks ");
                    int week = sc.nextInt();
                    sc.nextLine();

                    Truck truck = new Truck(type, week);

                    rentedVehicles.add(truck);

                    System.out.println("Rental Details ");
                    truck.displayDetails();
                    break;

                case 4:
                    System.out.println("Rented Vehicles ");

                    for (Vehicle v : rentedVehicles) {

                        v.displayDetails();

                        System.out.println("*******************");
                    }
                    break;

                case 5:
                    System.out.println(" Thank you ");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
