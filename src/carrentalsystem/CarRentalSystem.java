package carrentalsystem;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

/**
 * Main application controller for the Car Rental System.
 * Orchestrates the user interface and service interactions.
 * 
 * @author CarRentalSystem
 * @version 2.0
 */
public class CarRentalSystem {
    
    private static VehicleService vehicleService;
    private static RentalService rentalService;
    private static CustomerService customerService;
    
    // Formatting constants
    private static final String HEADER_BORDER = "══════════════════════════════════════════════════════════";
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
    public static void main(String[] args) {
        initializeSystem();
        displayWelcomeMessage();
        runMainMenu();
        shutdownSystem();
    }
    
    private static void initializeSystem() {
        System.out.println("Initializing System...");
        
        // Load persistency
        DataManager.loadDatabase();
        
        // Initialize services (they use the singleton Database)
        vehicleService = new VehicleService();
        rentalService = new RentalService();
        customerService = new CustomerService();
        
        System.out.println("✅ System initialized successfully!");
        
        // Seed data if empty
        if (vehicleService.getTotalVehicles() == 0) {
            System.out.println("📝 Initializing default fleet configuration...");
            addSampleData();
        }
        System.out.println();
    }
    
    private static void addSampleData() {
        try {
            vehicleService.addVehicle(new Vehicle("V001", "Car", "Toyota", "Camry", 2022, "Silver", 350.00));
            vehicleService.addVehicle(new Vehicle("V002", "SUV", "Ford", "Explorer", 2023, "Black", 550.00));
            vehicleService.addVehicle(new Vehicle("V003", "Truck", "Chevrolet", "Silverado", 2021, "White", 600.00));
            vehicleService.addVehicle(new Vehicle("V004", "Van", "Mercedes", "Sprinter", 2022, "Blue", 500.00));
            vehicleService.addVehicle(new Vehicle("V005", "Car", "Honda", "Civic", 2023, "Red", 300.00));
        } catch (Exception e) {
            System.err.println("Error seeding data: " + e.getMessage());
        }
    }
    
    private static void displayWelcomeMessage() {
        printHeader("DRIVEEASY CAR RENTAL SYSTEM");
        System.out.println("             Professional Vehicle Management             ");
        System.out.println("╚" + HEADER_BORDER + "╝");
        System.out.println();
    }
    
    private static void runMainMenu() {
        int choice;
        do {
            displayMainMenu();
            choice = InputValidator.readIntInRange("Enter your choice: ", 0, 12);
            System.out.println();
            
            try {
                processMenuChoice(choice);
            } catch (Exception e) {
                System.out.println("❌ An unexpected error occurred: " + e.getMessage());
                e.printStackTrace();
            }
            
            if (choice != 0) {
                InputValidator.pressEnterToContinue();
            }
        } while (choice != 0);
    }
    
    private static void processMenuChoice(int choice) {
        switch (choice) {
            case 1 -> addVehicleUI();
            case 2 -> viewFleetUI();
            case 3 -> searchVehiclesUI();
            case 4 -> rentVehicleUI();
            case 5 -> returnVehicleUI();
            case 6 -> viewActiveRentalsUI();
            case 7 -> viewRentalHistoryUI();
            case 8 -> viewCustomersUI();
            case 9 -> generateReportsUI();
            case 10 -> viewStatisticsUI();
            case 11 -> viewOverdueRentalsUI();
            case 12 -> removeVehicleUI();
            case 0 -> System.out.println("👋 Goodbye!");
        }
    }
    
    private static void displayMainMenu() {
        System.out.println("\n╔" + HEADER_BORDER + "╗");
        System.out.println("║                      MAIN MENU                           ║");
        System.out.println("╠" + HEADER_BORDER + "╣");
        System.out.println("║  VEHICLE MANAGEMENT                                       ║");
        System.out.println("║   1. Add New Vehicle      2. View Fleet                   ║");
        System.out.println("║   3. Search Vehicles     12. Remove Vehicle               ║");
        System.out.println("╠" + HEADER_BORDER + "╣");
        System.out.println("║  RENTAL MANAGEMENT                                        ║");
        System.out.println("║   4. Rent a Vehicle       5. Return a Vehicle             ║");
        System.out.println("║   6. Active Rentals       7. Rental History               ║");
        System.out.println("║  11. Overdue Rentals                                      ║");
        System.out.println("╠" + HEADER_BORDER + "╣");
        System.out.println("║  ADMINISTRATION                                           ║");
        System.out.println("║   8. View Customers       9. Generate Reports             ║");
        System.out.println("║  10. System Statistics    0. Exit                        ║");
        System.out.println("╚" + HEADER_BORDER + "╝");
    }

    // --- UI Methods ---

    private static void addVehicleUI() {
        printHeader("ADD NEW VEHICLE");
        
        String id = InputValidator.readString("Enter Vehicle ID: ");
        if (vehicleService.findVehicleById(id) != null) {
            System.out.println("❌ Vehicle ID already exists.");
            return;
        }
        
        String type = InputValidator.readString("Type (Car/SUV/Truck): ");
        String make = InputValidator.readString("Make: ");
        String model = InputValidator.readString("Model: ");
        int year = InputValidator.readPositiveInt("Year: ");
        String color = InputValidator.readString("Color: ");
        double rate = InputValidator.readPositiveDouble("Daily Rate (R): ");
        
        try {
            Vehicle v = new Vehicle(id, type, make, model, year, color, rate);
            if (vehicleService.addVehicle(v)) {
                System.out.println("✅ Vehicle added: " + v.getShortDescription());
            } else {
                System.out.println("❌ Failed to add vehicle.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Invalid input: " + e.getMessage());
        }
    }

    private static void viewFleetUI() {
        printHeader("FLEET LIST");
        List<Vehicle> vehicles = vehicleService.getAllVehicles();
        if (vehicles.isEmpty()) {
            System.out.println("📭 Fleet is empty.");
            return;
        }
        
        System.out.printf("%-8s | %-20s | %-10s | %-10s | %-8s%n", "ID", "Make/Model", "Type", "Rate", "Status");
        System.out.println("------------------------------------------------------------------");
        for (Vehicle v : vehicles) {
            System.out.printf("%-8s | %-20s | %-10s | R%-9.2f | %s%n", 
                v.getId(), v.getMake() + " " + v.getModel(), v.getType(), v.getDailyRate(), 
                v.isAvailable() ? "Available" : "Rented");
        }
    }

    private static void searchVehiclesUI() {
        printHeader("SEARCH VEHICLES");
        System.out.println("1. By Type");
        System.out.println("2. By Make/Model");
        int mode = InputValidator.readIntInRange("Select mode: ", 1, 2);
        
        List<Vehicle> results;
        if (mode == 1) {
            String type = InputValidator.readString("Enter Type: ");
            results = vehicleService.searchByType(type);
        } else {
            String term = InputValidator.readString("Enter Search Term: ");
            results = vehicleService.searchByMakeOrModel(term);
        }
        
        if (results.isEmpty()) {
            System.out.println("❌ No matches found.");
        } else {
            System.out.println("Found " + results.size() + " vehicles:");
            for (Vehicle v : results) System.out.println(v);
        }
    }

    private static void rentVehicleUI() {
        printHeader("RENT A VEHICLE");
        
        // Show available
        List<Vehicle> available = vehicleService.getAvailableVehicles();
        if (available.isEmpty()) {
            System.out.println("❌ No vehicles available.");
            return;
        }
        
        System.out.println("Available Vehicles:");
        for (Vehicle v : available) {
            System.out.println(" - " + v.getId() + ": " + v.getShortDescription());
        }
        
        String vId = InputValidator.readString("Enter Vehicle ID: ");
        Vehicle vehicle = vehicleService.findVehicleById(vId);
        
        if (vehicle == null || !vehicle.isAvailable()) {
            System.out.println("❌ Invalid or unavailable vehicle.");
            return;
        }
        
        String cName = InputValidator.readString("Enter Customer Name: ");
        Customer customer = customerService.addOrGetCustomer(new Customer(cName, "", "", ""));
        
        // If new customer (checking if fields are empty which we just passed as empty), prompt for details
        // Improvement: check if we actually found an existing one or created a shell
        if (customer.getEmail().isEmpty()) { 
             System.out.println("📝 New Customer Details required:");
             customer.setEmail(InputValidator.readString("Email: "));
             customer.setPhone(InputValidator.readString("Phone: "));
             customer.setLicenseNumber(InputValidator.readString("License No: "));
             // In a real app we'd update the DB, but addOrGetCustomer puts the reference in DB 
             // so modifying 'customer' object here updates the in-memory DB map value too 
             // because it's a reference.
        }
        
        int days = InputValidator.readPositiveInt("Rental Days: ");
        Rental rental = rentalService.createRental(vehicle, customer, days);
        
        if (rental != null) {
            System.out.println("✅ Rental Successful! Reference: " + rental.getRentalId());
            System.out.printf("Total Cost: R%.2f%n", rental.getTotalCost());
        } else {
            System.out.println("❌ Rental failed.");
        }
    }

    private static void returnVehicleUI() {
        printHeader("RETURN VEHICLE");
        String vId = InputValidator.readString("Enter Vehicle ID to return: ");
        
        Rental result = rentalService.returnVehicle(vId);
        if (result != null) {
            System.out.println("✅ Return Processed.");
            System.out.printf("Total Paid: R%.2f%n", result.getTotalCost());
            
            // Check for late fees
            double late = result.calculateLateFee(50.0);
            if (late > 0) {
                 System.out.printf("⚠️ Late Fee Applied: R%.2f%n", late);
            }
        } else {
            System.out.println("❌ No active rental found for this vehicle ID.");
        }
    }

    private static void viewActiveRentalsUI() {
        printHeader("ACTIVE RENTALS");
        List<Rental> rentals = rentalService.getActiveRentals();
        printRentalList(rentals);
    }
    
    private static void viewRentalHistoryUI() {
        printHeader("RENTAL HISTORY");
        List<Rental> history = rentalService.getRentalHistory();
        printRentalList(history);
    }
    
    // Helper to print rentals with resolved names
    private static void printRentalList(List<Rental> rentals) {
        if (rentals.isEmpty()) {
            System.out.println("📭 No rentals found.");
            return;
        }
        
        System.out.printf("%-12s | %-15s | %-15s | %-10s | %-8s%n", "Rental ID", "Customer", "Vehicle", "Return Date", "Status");
        System.out.println("-------------------------------------------------------------------------");
        
        for (Rental r : rentals) {
            String cName = "Unknown";
            String vName = "Unknown";
            
            Customer c = customerService.findCustomerById(r.getCustomerId());
            if (c != null) cName = c.getName();
            
            Vehicle v = vehicleService.findVehicleById(r.getVehicleId());
            if (v != null) vName = v.getMake() + " " + v.getModel();
            
            System.out.printf("%-12s | %-15s | %-15s | %-10s | %-8s%n", 
                    r.getRentalId(), 
                    truncate(cName, 15), 
                    truncate(vName, 15), 
                    r.getExpectedReturnDate().format(DATE_FMT),
                    r.isReturned() ? "Returned" : "Active");
        }
    }

    private static void viewCustomersUI() {
        printHeader("CUSTOMER LIST");
        for (Customer c : customerService.getAllCustomers()) {
            System.out.println(c);
        }
    }
    
    private static void generateReportsUI() {
        printHeader("REPORTS");
        System.out.println("1. Financial Summary");
        System.out.println("2. Vehicle Performance");
        
        int choice = InputValidator.readIntInRange("Select Report: ", 1, 2);
        if (choice == 1) {
            System.out.printf("Total Active Revenue: R%.2f%n", rentalService.getActiveRevenue());
            System.out.printf("Total Lifetime Revenue: R%.2f%n", rentalService.getTotalRevenue());
        } else {
            List<Vehicle> vehicles = vehicleService.getAllVehicles();
             // Sort by revenue
            vehicles.sort((v1, v2) -> Double.compare(v2.getTotalRevenue(), v1.getTotalRevenue()));
            
            System.out.println("Top Performing Vehicles:");
            for (Vehicle v : vehicles) {
                System.out.printf("%s: R%.2f (%d rentals)%n", v.getShortDescription(), v.getTotalRevenue(), v.getTotalRentals());
            }
        }
    }
    
    private static void viewStatisticsUI() {
        printHeader("STATISTICS");
        System.out.println("Total Fleet: " + vehicleService.getTotalVehicles());
        System.out.println("Available: " + vehicleService.getAvailableCount());
        System.out.println("Active Rentals: " + rentalService.getActiveRentals().size());
        System.out.println("Total Customers: " + customerService.getTotalCustomers());
    }
    
    private static void viewOverdueRentalsUI() {
        printHeader("OVERDUE RENTALS");
        List<Rental> overdue = rentalService.getOverdueRentals();
        if (overdue.isEmpty()) {
            System.out.println("✅ No overdue rentals.");
        } else {
            printRentalList(overdue);
        }
    }
    
    private static void removeVehicleUI() {
        printHeader("REMOVE VEHICLE");
        String id = InputValidator.readString("Enter Vehicle ID: ");
        if (vehicleService.removeVehicle(id)) {
            System.out.println("✅ Vehicle removed.");
        } else {
            System.out.println("❌ Remove failed (Vehicle might be rented or ID invalid).");
        }
    }

    private static void shutdownSystem() {
        System.out.println("Saving data...");
        if (DataManager.saveDatabase()) {
            System.out.println("✅ Data saved.");
        } else {
            System.out.println("❌ Failed to save data.");
        }
    }
    
    private static void printHeader(String title) {
        System.out.println("\n╔" + HEADER_BORDER + "╗");
        System.out.printf("║ %-56s ║%n", center(title, 56));
        System.out.println("╚" + HEADER_BORDER + "╝");
    }
    
    private static String center(String s, int width) {
        if (s.length() >= width) return s;
        int padding = (width - s.length()) / 2;
        return " ".repeat(padding) + s + " ".repeat(width - s.length() - padding);
    }
    
    private static String truncate(String s, int len) {
        if (s.length() <= len) return s;
        return s.substring(0, len-3) + "...";
    }
}
