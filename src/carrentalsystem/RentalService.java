package carrentalsystem;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class for managing rental operations.
 * Handles business logic for rentals and interacts with the Database.
 * 
 * @author CarRentalSystem
 * @version 2.0
 */
public class RentalService {
    private final Database database;
    private static final double DEFAULT_LATE_FEE = 50.0;
    
    public RentalService() {
        this.database = Database.getInstance();
    }
    
    // For testing or custom database injection
    public RentalService(Database database) {
        this.database = database;
    }
    
    /**
     * Creates a new rental transaction.
     * 
     * @param vehicle The vehicle to rent
     * @param customer The customer renting the vehicle
     * @param days Number of rental days
     * @return The created rental, or null if vehicle is not available
     */
    public Rental createRental(Vehicle vehicle, Customer customer, int days) {
        if (!vehicle.isAvailable()) {
            return null;
        }
        
        String rentalId = "RENT-" + String.format("%06d", database.getNextRentalId());
        // Note: Rental now stores IDs, not objects
        Rental rental = new Rental(rentalId, vehicle.getId(), customer.getId(), days, vehicle.getDailyRate());
        
        vehicle.setAvailable(false);
        vehicle.incrementTotalRentals();
        
        database.addRental(rental);
        return rental;
    }
    
    /**
     * Returns a rented vehicle.
     * 
     * @param vehicleId The ID of the vehicle to return
     * @return The rental transaction if found, null otherwise
     */
    public Rental returnVehicle(String vehicleId) {
        Rental rental = findActiveRentalByVehicleId(vehicleId);
        if (rental == null) {
            return null;
        }
        
        Vehicle vehicle = database.getVehicle(rental.getVehicleId());
        if (vehicle == null) {
             // Data integrity error - vehicle missing from DB?
             return null;
        }
        
        rental.returnVehicle();
        vehicle.setAvailable(true);
        vehicle.addRevenue(rental.getTotalCost());
        
        // Calculate and add late fees if applicable
        double lateFee = rental.calculateLateFee(DEFAULT_LATE_FEE);
        if (lateFee > 0) {
            vehicle.addRevenue(lateFee);
        }
        
        // Note: We don't remove the rental from DB; it just stays marked as returned.
        return rental;
    }
    
    public Rental findActiveRentalByVehicleId(String vehicleId) {
        return database.getActiveRentals().stream()
                .filter(r -> r.getVehicleId().equalsIgnoreCase(vehicleId))
                .findFirst()
                .orElse(null);
    }
    
    public Rental findRentalById(String rentalId) {
        return database.getRental(rentalId);
    }
    
    public List<Rental> getActiveRentals() {
        return database.getActiveRentals();
    }
    
    public List<Rental> getRentalHistory() {
        return database.getAllRentals().stream()
                .filter(Rental::isReturned)
                .collect(Collectors.toList());
    }
    
    public List<Rental> getRentalsByCustomer(String customerId) {
        return database.getRentalsByCustomer(customerId);
    }
    
    // Helper to get revenue from currently active rentals (accrued so far)
    public double getActiveRevenue() {
        return database.getActiveRentals().stream()
                .mapToDouble(Rental::getTotalCost)
                .sum();
    }
    
    public double getTotalRevenue() {
         // Sum of all rentals in the system
         return database.getAllRentals().stream()
                 .mapToDouble(Rental::getTotalCost)
                 .sum();
    }
    
    public List<Rental> getOverdueRentals() {
        LocalDate today = LocalDate.now();
        return database.getActiveRentals().stream()
                .filter(r -> r.getExpectedReturnDate().isBefore(today))
                .collect(Collectors.toList());
    }
    
    // Proxy method for DB next ID (if still needed externally)
    public int getNextRentalId() {
        return database.getNextRentalIdValue();
    }
}
