package carrentalsystem;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

/**
 * Represents a customer in the car rental system.
 * 
 * @author CarRentalSystem
 * @version 2.0
 */
public class Customer implements Serializable {
    private static final long serialVersionUID = 2L;
    
    private String id;
    private String name;
    private String email;
    private String phone;
    private String licenseNumber;
    
    /**
     * Constructs a new Customer.
     * 
     * @param name Customer's full name
     * @param email Customer's email
     * @param phone Customer's phone
     * @param licenseNumber Driver's license number
     */
    public Customer(String name, String email, String phone, String licenseNumber) {
        this.id = UUID.randomUUID().toString();
        setName(name);
        setEmail(email);
        setPhone(phone);
        setLicenseNumber(licenseNumber);
    }
    
    public Customer(String id, String name, String email, String phone, String licenseNumber) {
        this.id = id;
        setName(name);
        setEmail(email);
        setPhone(phone);
        setLicenseNumber(licenseNumber);
    }

    public String getId() { return id; }
    
    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Customer name cannot be empty.");
        this.name = name.trim();
    }
    
    public String getEmail() { return email; }
    public void setEmail(String email) {
        // Basic email validation could be added here
        this.email = (email != null) ? email.trim() : "";
    }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) {
        this.phone = (phone != null) ? phone.trim() : "";
    }
    
    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = (licenseNumber != null) ? licenseNumber.trim() : "";
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Customer customer = (Customer) o;
        return Objects.equals(id, customer.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("ID: %s | Name: %-20s | License: %s", id.substring(0, 8), name, licenseNumber);
    }
}

