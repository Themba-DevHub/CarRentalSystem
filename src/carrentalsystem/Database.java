package carrentalsystem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * In-memory database simulating a relational database.
 * Enforces constraints and manages relationships.
 * 
 * @author CarRentalSystem
 */
public class Database {
    private static Database instance;
    
    private Map<String, Vehicle> vehicles;
    private Map<String, Customer> customers;
    private Map<String, Rental> rentals;
    private int nextRentalId;
    
    private Database() {
        this.vehicles = new HashMap<>();
        this.customers = new HashMap<>();
        this.rentals = new HashMap<>();
        this.nextRentalId = 1;
    }
    
    public static synchronized Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }
    
    public void loadData(Map<String, Vehicle> vehicles, Map<String, Customer> customers, 
                         Map<String, Rental> rentals, int nextRentalId) {
        this.vehicles = vehicles != null ? vehicles : new HashMap<>();
        this.customers = customers != null ? customers : new HashMap<>();
        this.rentals = rentals != null ? rentals : new HashMap<>();
        this.nextRentalId = nextRentalId;
    }
    
    // --- Vehicle Operations ---
    public void addVehicle(Vehicle vehicle) {
        if (vehicles.containsKey(vehicle.getId())) {
            throw new IllegalArgumentException("Vehicle with ID " + vehicle.getId() + " already exists.");
        }
        vehicles.put(vehicle.getId(), vehicle);
    }
    
    public Vehicle getVehicle(String id) {
        return vehicles.get(id);
    }
    
    public List<Vehicle> getAllVehicles() {
        return new ArrayList<>(vehicles.values());
    }
    
    public void removeVehicle(String id) {
        if (rentals.values().stream()
                .anyMatch(r -> r.getVehicleId().equals(id) && !r.isReturned())) {
            throw new IllegalStateException("Cannot remove vehicle that is currently rented.");
        }
        vehicles.remove(id);
    }
    
    // --- Customer Operations ---
    public void addCustomer(Customer customer) {
        // Enforce unique email constraint if email exists
        if (!customer.getEmail().isEmpty() && customers.values().stream()
                .anyMatch(c -> c.getEmail().equalsIgnoreCase(customer.getEmail()) && !c.getId().equals(customer.getId()))) {
            throw new IllegalArgumentException("Customer with email " + customer.getEmail() + " already exists.");
        }
        customers.put(customer.getId(), customer);
    }
    
    public Customer getCustomer(String id) {
        return customers.get(id);
    }
    
    public Customer getCustomerByName(String name) {
        return customers.values().stream()
                .filter(c -> c.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }
    
    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customers.values());
    }
    
    // --- Rental Operations ---
    public void addRental(Rental rental) {
        if (rentals.containsKey(rental.getRentalId())) {
            throw new IllegalArgumentException("Rental ID already exists.");
        }
        if (!vehicles.containsKey(rental.getVehicleId())) {
            throw new IllegalArgumentException("Invalid vehicle ID.");
        }
        if (!customers.containsKey(rental.getCustomerId())) {
            throw new IllegalArgumentException("Invalid customer ID.");
        }
        rentals.put(rental.getRentalId(), rental);
    }
    
    public Rental getRental(String id) {
        return rentals.get(id);
    }
    
    public List<Rental> getAllRentals() {
        return new ArrayList<>(rentals.values());
    }
    
    public List<Rental> getRentalsByCustomer(String customerId) {
        return rentals.values().stream()
                .filter(r -> r.getCustomerId().equals(customerId))
                .collect(Collectors.toList());
    }
    
    public List<Rental> getActiveRentals() {
        return rentals.values().stream()
                .filter(r -> !r.isReturned())
                .collect(Collectors.toList());
    }
    
    public synchronized int getNextRentalId() {
        return nextRentalId++;
    }

    public Map<String, Vehicle> getVehicleMap() { return vehicles; }
    public Map<String, Customer> getCustomerMap() { return customers; }
    public Map<String, Rental> getRentalMap() { return rentals; }
    public int getNextRentalIdValue() { return nextRentalId; }
}
