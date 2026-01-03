package carrentalsystem;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class for managing vehicle operations.
 * Acts as a facade over the Database for vehicle-related logic.
 * 
 * @author CarRentalSystem
 * @version 2.0
 */
public class VehicleService {
    private final Database database;
    
    public VehicleService() {
        this.database = Database.getInstance();
    }
    
    // For testing or custom database injection
    public VehicleService(Database database) {
        this.database = database;
    }
    
    public boolean addVehicle(Vehicle vehicle) {
        try {
            database.addVehicle(vehicle);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
    
    public boolean removeVehicle(String vehicleId) {
        try {
            database.removeVehicle(vehicleId);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public Vehicle findVehicleById(String vehicleId) {
        return database.getVehicle(vehicleId);
    }
    
    public List<Vehicle> getAllVehicles() {
        return database.getAllVehicles();
    }
    
    public List<Vehicle> getAvailableVehicles() {
        return database.getAllVehicles().stream()
                .filter(Vehicle::isAvailable)
                .collect(Collectors.toList());
    }
    
    public List<Vehicle> getRentedVehicles() {
        return database.getAllVehicles().stream()
                .filter(v -> !v.isAvailable())
                .collect(Collectors.toList());
    }
    
    public List<Vehicle> searchByType(String type) {
        return database.getAllVehicles().stream()
                .filter(v -> v.getType().equalsIgnoreCase(type))
                .collect(Collectors.toList());
    }
    
    public List<Vehicle> searchByMakeOrModel(String searchTerm) {
        String lowerTerm = searchTerm.toLowerCase();
        return database.getAllVehicles().stream()
                .filter(v -> v.getMake().toLowerCase().contains(lowerTerm) ||
                             v.getModel().toLowerCase().contains(lowerTerm))
                .collect(Collectors.toList());
    }
    
    public int getTotalVehicles() {
        return database.getAllVehicles().size();
    }
    
    public int getAvailableCount() {
        return (int) database.getAllVehicles().stream().filter(Vehicle::isAvailable).count();
    }
    
    public double getTotalRevenue() {
        return database.getAllVehicles().stream()
                .mapToDouble(Vehicle::getTotalRevenue)
                .sum();
    }
}

