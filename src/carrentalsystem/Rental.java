package carrentalsystem;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * Represents a rental transaction in the car rental system.
 * Stores relationships via IDs to ensure data consistency.
 * 
 * @author CarRentalSystem
 * @version 2.0
 */
public class Rental implements Serializable {
    private static final long serialVersionUID = 2L;
    
    private String rentalId;
    private String vehicleId;
    private String customerId;
    private LocalDate rentalDate;
    private LocalDate returnDate;
    private LocalDate expectedReturnDate;
    private int days;
    private double dailyRateSnapshot; // Snapshot of rate at time of rental
    private double totalCost;
    private boolean isReturned;
    private String notes;
    
    /**
     * Constructs a new Rental transaction.
     * 
     * @param rentalId Unique rental ID
     * @param vehicleId ID of the rented vehicle
     * @param customerId ID of the customer
     * @param days Duration of rental
     * @param dailyRate Current daily rate of the vehicle
     */
    public Rental(String rentalId, String vehicleId, String customerId, int days, double dailyRate) {
        if (rentalId == null || vehicleId == null || customerId == null) {
            throw new IllegalArgumentException("IDs cannot be null.");
        }
        if (days <= 0) {
            throw new IllegalArgumentException("Rental days must be positive.");
        }
        
        this.rentalId = rentalId;
        this.vehicleId = vehicleId;
        this.customerId = customerId;
        this.rentalDate = LocalDate.now();
        this.days = days;
        this.expectedReturnDate = rentalDate.plusDays(days);
        this.dailyRateSnapshot = dailyRate;
        this.totalCost = dailyRate * days;
        this.isReturned = false;
        this.notes = "";
    }
    
    /**
     * Extended constructor for history/restoration.
     */
    public Rental(String rentalId, String vehicleId, String customerId, int days, double dailyRate, LocalDate rentalDate) {
        this(rentalId, vehicleId, customerId, days, dailyRate);
        this.rentalDate = rentalDate;
        this.expectedReturnDate = rentalDate.plusDays(days);
    }
    
    public void returnVehicle() {
        if (isReturned) return; // Already returned
        this.isReturned = true;
        this.returnDate = LocalDate.now();
    }
    
    public double calculateLateFee(double lateFeePerDay) {
        if (isReturned && returnDate != null && returnDate.isAfter(expectedReturnDate)) {
            long daysLate = ChronoUnit.DAYS.between(expectedReturnDate, returnDate);
            return daysLate * lateFeePerDay;
        }
        return 0.0;
    }

    // Getters
    public String getRentalId() { return rentalId; }
    public String getVehicleId() { return vehicleId; }
    public String getCustomerId() { return customerId; }
    public LocalDate getRentalDate() { return rentalDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public LocalDate getExpectedReturnDate() { return expectedReturnDate; }
    public int getDays() { return days; }
    public double getTotalCost() { return totalCost; }
    public boolean isReturned() { return isReturned; }
    public String getNotes() { return notes; }
    
    public void setNotes(String notes) {
        this.notes = notes;
    }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String returnInfo = (isReturned && returnDate != null) ? returnDate.format(formatter) : "N/A";
        
        return String.format("Rental ID: %s | Vehicle: %s | Customer: %s | Due: %s | Status: %s",
                rentalId, vehicleId, customerId, expectedReturnDate.format(formatter), 
                isReturned ? "Returned" : "Active");
    }
}

