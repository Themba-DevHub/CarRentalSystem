package carrentalsystem;

import java.io.Serializable;
import java.util.Objects;

/**
 * Represents a vehicle in the car rental system.
 * This class serves as a data model with validation.
 * 
 * @author CarRentalSystem
 * @version 2.0
 */
public class Vehicle implements Serializable {
    private static final long serialVersionUID = 2L;
    
    private String id;
    private String type;
    private String make;
    private String model;
    private int year;
    private String color;
    private double dailyRate;
    private boolean available;
    private int totalRentals;
    private double totalRevenue;
    
    /**
     * Constructs a new Vehicle with specified details.
     * 
     * @param id Unique identifier
     * @param type Vehicle type (e.g., Car, SUV)
     * @param make Manufacturer
     * @param model Model name
     * @param year Manufacturing year
     * @param color Vehicle color
     * @param dailyRate Rental rate per day
     * @throws IllegalArgumentException if required fields are null or invalid
     */
    public Vehicle(String id, String type, String make, String model, int year, String color, double dailyRate) {
        setId(id);
        setType(type);
        setMake(make);
        setModel(model);
        setYear(year);
        setColor(color);
        setDailyRate(dailyRate);
        this.available = true;
        this.totalRentals = 0;
        this.totalRevenue = 0.0;
    }
    
    // Getters
    public String getId() { return id; }
    public String getType() { return type; }
    public String getMake() { return make; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public String getColor() { return color; }
    public double getDailyRate() { return dailyRate; }
    public boolean isAvailable() { return available; }
    public int getTotalRentals() { return totalRentals; }
    public double getTotalRevenue() { return totalRevenue; }
    
    // Setters with Validation
    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("Vehicle ID cannot be empty.");
        this.id = id.trim();
    }
    
    public void setType(String type) {
        if (type == null || type.trim().isEmpty()) throw new IllegalArgumentException("Vehicle type cannot be empty.");
        this.type = type.trim();
    }
    
    public void setMake(String make) {
        if (make == null || make.trim().isEmpty()) throw new IllegalArgumentException("Vehicle make cannot be empty.");
        this.make = make.trim();
    }
    
    public void setModel(String model) {
        if (model == null || model.trim().isEmpty()) throw new IllegalArgumentException("Vehicle model cannot be empty.");
        this.model = model.trim();
    }
    
    public void setYear(int year) {
        if (year < 1900 || year > 2100) throw new IllegalArgumentException("Invalid vehicle year: " + year);
        this.year = year;
    }
    
    public void setColor(String color) {
        if (color == null || color.trim().isEmpty()) throw new IllegalArgumentException("Vehicle color cannot be empty.");
        this.color = color.trim();
    }
    
    public void setDailyRate(double dailyRate) {
        if (dailyRate < 0) throw new IllegalArgumentException("Daily rate cannot be negative.");
        this.dailyRate = dailyRate;
    }
    
    public void setAvailable(boolean available) {
        this.available = available;
    }
    
    // Business Logic Methods
    public void incrementTotalRentals() {
         this.totalRentals++;
    }
    
    public void addRevenue(double amount) {
         if (amount < 0) throw new IllegalArgumentException("Revenue cannot be negative.");
         this.totalRevenue += amount;
    }

    public void recordRental(double revenue) {
        incrementTotalRentals();
        addRevenue(revenue);
    }
    
    public String getFullName() {
        return String.format("%s %s %s", make, model, type);
    }
    
    public String getShortDescription() {
        return String.format("%s %s (%s) - R%.2f/day", make, model, type, dailyRate);
    }
    
    @Override
    public String toString() {
        return String.format("ID: %-6s | %-4d %-15s | %-10s | %-8s | Rate: R%7.2f | %s",
                id, year, make + " " + model, type, color, dailyRate, 
                (available ? "Available" : "On Rent"));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vehicle vehicle = (Vehicle) o;
        return Objects.equals(id, vehicle.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

