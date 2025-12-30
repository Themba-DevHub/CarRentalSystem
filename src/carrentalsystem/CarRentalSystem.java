/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package carrentalsystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CarRentalSystem {

    // --- Class to represent a Vehicle ---
    static class Vehicle {
        String id;
        String type;      // e.g., Car, Truck, Van
        String model;
        double dailyRate;
        boolean available;

        public Vehicle(String id, String type, String model, double dailyRate) {
            this.id = id;
            this.type = type;
            this.model = model;
            this.dailyRate = dailyRate;
            this.available = true;
        }
    }

    // --- Class to represent a Rental Transaction ---
    static class Rental {
        Vehicle vehicle;
        String customerName;
        int days;
        double totalCost;

        public Rental(Vehicle vehicle, String customerName, int days) {
            this.vehicle = vehicle;
            this.customerName = customerName;
            this.days = days;
            this.totalCost = vehicle.dailyRate * days;
        }
    }

    // --- Global lists for vehicles and rentals ---
    static List<Vehicle> fleet = new ArrayList<>();
    static List<Rental> activeRentals = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        System.out.println("======================================");
        System.out.println("    Welcome to DriveEasy Car Rentals");
        System.out.println("======================================");

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Add New Vehicle");
            System.out.println("2. View Fleet");
            System.out.println("3. Rent a Vehicle");
            System.out.println("4. Return a Vehicle");
            System.out.println("5. Generate Report");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addVehicle();
                case 2 -> viewFleet();
                case 3 -> rentVehicle();
                case 4 -> returnVehicle();
                case 5 -> generateReport();
                case 0 -> System.out.println("Exiting system. Goodbye!");
                default -> System.out.println("Invalid choice, please try again.");
            }

        } while (choice != 0);
    }

    // --- 1. Add New Vehicle to Fleet ---
    public static void addVehicle() {
        System.out.print("Enter Vehicle ID: ");
        String id = input.nextLine();

        System.out.print("Enter Vehicle Type (Car/Truck/Van): ");
        String type = input.nextLine();

        System.out.print("Enter Vehicle Model: ");
        String model = input.nextLine();

        System.out.print("Enter Daily Rental Rate: R");
        double rate = input.nextDouble();

        Vehicle v = new Vehicle(id, type, model, rate);
        fleet.add(v);

        System.out.println("✅ Vehicle added successfully!");
    }

    // --- 2. View Fleet ---
    public static void viewFleet() {
        if (fleet.isEmpty()) {
            System.out.println("No vehicles in the fleet yet.");
            return;
        }

        System.out.println("\n--- FLEET LIST ---");
        for (Vehicle v : fleet) {
            System.out.printf("ID: %s | Type: %s | Model: %s | Rate: R%.2f | Status: %s%n",
                    v.id, v.type, v.model, v.dailyRate, (v.available ? "Available" : "Rented"));
        }
    }

    // --- 3. Rent a Vehicle ---
    public static void rentVehicle() {
        if (fleet.isEmpty()) {
            System.out.println("No vehicles available to rent.");
            return;
        }

        System.out.println("\nAvailable Vehicles:");
        for (Vehicle v : fleet) {
            if (v.available) {
                System.out.printf("ID: %s | %s (%s) | R%.2f per day%n", v.id, v.model, v.type, v.dailyRate);
            }
        }

        System.out.print("\nEnter Vehicle ID to rent: ");
        String id = input.nextLine();

        Vehicle selected = null;
        for (Vehicle v : fleet) {
            if (v.id.equalsIgnoreCase(id) && v.available) {
                selected = v;
                break;
            }
        }

        if (selected == null) {
            System.out.println("❌ Vehicle not found or already rented.");
            return;
        }

        System.out.print("Enter Customer Name: ");
        String name = input.nextLine();

        System.out.print("Enter Number of Days: ");
        int days = input.nextInt();

        Rental rental = new Rental(selected, name, days);
        activeRentals.add(rental);
        selected.available = false;

        System.out.printf("✅ %s rented %s for %d days. Total Cost: R%.2f%n",
                name, selected.model, days, rental.totalCost);
    }

    // --- 4. Return a Vehicle ---
    public static void returnVehicle() {
        if (activeRentals.isEmpty()) {
            System.out.println("No active rentals to return.");
            return;
        }

        System.out.print("Enter Vehicle ID to return: ");
        String id = input.nextLine();

        Rental foundRental = null;
        for (Rental r : activeRentals) {
            if (r.vehicle.id.equalsIgnoreCase(id)) {
                foundRental = r;
                break;
            }
        }

        if (foundRental == null) {
            System.out.println("❌ Rental not found.");
            return;
        }

        foundRental.vehicle.available = true;
        activeRentals.remove(foundRental);
        System.out.println("✅ Vehicle returned successfully!");
        System.out.printf("Total paid by %s: R%.2f%n", foundRental.customerName, foundRental.totalCost);
    }

    // --- 5. Generate Report ---
    public static void generateReport() {
        System.out.println("\n--- ACTIVE RENTALS REPORT ---");
        double totalRevenue = 0;

        if (activeRentals.isEmpty()) {
            System.out.println("No active rentals currently.");
        } else {
            for (Rental r : activeRentals) {
                System.out.printf("Customer: %-10s | Vehicle: %-10s | Days: %d | Total: R%.2f%n",
                        r.customerName, r.vehicle.model, r.days, r.totalCost);
                totalRevenue += r.totalCost;
            }
        }

        System.out.println("--------------------------------------");
        System.out.printf("Total Active Revenue: R%.2f%n", totalRevenue);
    }
}

