package carrentalsystem;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Manages data persistence for the car rental system.
 * Handles saving and loading of the database state.
 * 
 * @author CarRentalSystem
 * @version 2.0
 */
public class DataManager {
    private static final String DATA_FILE = "data/database.dat";
    
    /**
     * Saves the current database state to a single file.
     * This ensures atomicity of the database state.
     * 
     * @return true if saved successfully
     */
    public static boolean saveDatabase() {
        Database db = Database.getInstance();
        try {
            File dataDir = new File("data");
            if (!dataDir.exists()) {
                dataDir.mkdirs();
            }
            
            DatabaseState state = new DatabaseState(
                db.getVehicleMap(),
                db.getCustomerMap(),
                db.getRentalMap(),
                db.getNextRentalIdValue()
            );
            
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
                oos.writeObject(state);
            }
            return true;
        } catch (IOException e) {
            System.err.println("Error saving database: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Loads the database state from file.
     * 
     * @return true if loaded successfully
     */
    @SuppressWarnings("unchecked")
    public static boolean loadDatabase() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            return false;
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            DatabaseState state = (DatabaseState) ois.readObject();
            Database.getInstance().loadData(
                state.vehicles,
                state.customers,
                state.rentals,
                state.nextRentalId
            );
            return true;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading database: " + e.getMessage());
            // If load fails, we start with empty DB
            return false; 
        }
    }
    
    /**
     * Serializable container for database state.
     */
    private static class DatabaseState implements Serializable {
        private static final long serialVersionUID = 1L;
        
        Map<String, Vehicle> vehicles;
        Map<String, Customer> customers;
        Map<String, Rental> rentals;
        int nextRentalId;
        
        public DatabaseState(Map<String, Vehicle> vehicles, Map<String, Customer> customers, 
                             Map<String, Rental> rentals, int nextRentalId) {
            this.vehicles = vehicles != null ? vehicles : new HashMap<>();
            this.customers = customers != null ? customers : new HashMap<>();
            this.rentals = rentals != null ? rentals : new HashMap<>();
            this.nextRentalId = nextRentalId;
        }
    }
}

