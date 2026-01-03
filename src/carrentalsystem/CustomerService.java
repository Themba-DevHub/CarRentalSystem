package carrentalsystem;

import java.util.List;

/**
 * Service class for managing customer operations.
 * Acts as a facade over the Database for customer-related logic.
 * 
 * @author CarRentalSystem
 * @version 2.0
 */
public class CustomerService {
    private final Database database;
    
    public CustomerService() {
        this.database = Database.getInstance();
    }
    
    public CustomerService(Database database) {
        this.database = database;
    }
    
    public Customer addOrGetCustomer(Customer customer) {
        // Try to find by ID first if present (not common in this flow as ID is random)
        // Then try find by Name (or Email if we had it populated always)
        Customer existing = findCustomerByName(customer.getName());
        if (existing != null) {
            return existing;
        }
        
        // If email is provided, check by email too
        if (!customer.getEmail().isEmpty()) {
            existing = database.getAllCustomers().stream()
                    .filter(c -> c.getEmail().equalsIgnoreCase(customer.getEmail()))
                    .findFirst().orElse(null);
            if (existing != null) return existing;
        }
        
        try {
            database.addCustomer(customer);
            return customer;
        } catch (IllegalArgumentException e) {
            // Should not happen if we checked, but concurrency might cause it
            return findCustomerByName(customer.getName());
        }
    }
    
    public Customer findCustomerByName(String name) {
        return database.getCustomerByName(name);
    }
    
    public Customer findCustomerById(String id) {
        return database.getCustomer(id);
    }
    
    public List<Customer> getAllCustomers() {
        return database.getAllCustomers();
    }
    
    public int getTotalCustomers() {
        return database.getAllCustomers().size();
    }
}

