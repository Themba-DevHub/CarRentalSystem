# 🚗 DriveEasy Car Rental System

A comprehensive, professional-grade car rental management system built with Java. This application provides a complete solution for managing vehicles, customers, and rental transactions with data persistence and advanced reporting features.

## ✨ Features

### 🚙 Vehicle Management
- **Add Vehicles**: Add new vehicles with detailed information (ID, type, make, model, year, color, daily rate)
- **View Fleet**: Display all vehicles with availability status
- **Search Vehicles**: Search by type, make, or model
- **Remove Vehicles**: Remove vehicles from the fleet (only if not currently rented)
- **Vehicle Statistics**: Track total rentals and revenue per vehicle

### 📋 Rental Management
- **Rent Vehicles**: Create rental transactions with customer information
- **Return Vehicles**: Process vehicle returns with automatic late fee calculation
- **Active Rentals**: View all currently active rentals
- **Rental History**: Access complete rental transaction history
- **Overdue Tracking**: Identify and manage overdue rentals
- **Date Tracking**: Automatic tracking of rental dates, expected returns, and actual returns

### 👥 Customer Management
- **Customer Registration**: Register new customers with contact information
- **Customer History**: Track rental history for each customer
- **Customer Search**: Find customers by name

### 📊 Reporting & Analytics
- **Active Rentals Report**: View all current rentals
- **Rental History Report**: Complete transaction history
- **Revenue Report**: Track active, historical, and total revenue
- **Vehicle Performance Report**: Analyze vehicle utilization and revenue
- **System Statistics**: Comprehensive system overview with key metrics

### 💾 Data Persistence
- **Automatic Save/Load**: All data is automatically saved to files
- **Data Integrity**: System state is preserved between sessions
- **Safe Shutdown**: Data is saved on system exit

## 🏗️ Architecture

The system follows best practices with a clean, modular architecture:

### Core Classes
- **`Vehicle`**: Represents a vehicle with all its properties and statistics
- **`Customer`**: Represents a customer with contact information and rental history
- **`Rental`**: Represents a rental transaction with dates and cost tracking

### Service Layer
- **`VehicleService`**: Manages all vehicle-related operations
- **`RentalService`**: Handles rental transactions and history
- **`CustomerService`**: Manages customer data and operations

### Data Management
- **`DataManager`**: Handles serialization and persistence of all system data
- **`InputValidator`**: Provides robust input validation and user-friendly prompts

### Main Application
- **`CarRentalSystem`**: Main application class with console-based UI

## 🚀 Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- NetBeans IDE (recommended) or any Java IDE
- Windows, macOS, or Linux operating system

### Installation

1. **Clone or Download** the project to your local machine

2. **Open in NetBeans**:
   - Launch NetBeans IDE
   - File → Open Project
   - Navigate to the project directory
   - Select the project and click "Open Project"

3. **Build the Project**:
   - Right-click on the project in NetBeans
   - Select "Clean and Build"

4. **Run the Application**:
   - Right-click on the project
   - Select "Run" or press F6
   - Alternatively, run from command line:
     ```bash
     java -jar dist/CarRentalSystem.jar
     ```

## 📖 Usage Guide

### Starting the System
When you first run the application, the system will:
1. Initialize and load any existing data
2. If no data exists, it will create sample vehicles for demonstration
3. Display the main menu

### Main Menu Options

#### Vehicle Management
1. **Add New Vehicle**: Add vehicles to your fleet with complete details
2. **View Fleet**: See all vehicles with their current status
3. **Search Vehicles**: Find vehicles by type, make, or model
12. **Remove Vehicle**: Remove vehicles from the fleet (only if available)

#### Rental Management
4. **Rent a Vehicle**: Create a new rental transaction
5. **Return a Vehicle**: Process a vehicle return
6. **View Active Rentals**: See all currently active rentals
7. **View Rental History**: Access complete rental history
11. **View Overdue Rentals**: Identify rentals that are past due

#### Customer & Reports
8. **View Customers**: See all registered customers
9. **Generate Reports**: Access various business reports
10. **View Statistics**: See comprehensive system statistics

### Data Storage
- All data is automatically saved to the `data/` directory
- Files are created automatically on first run
- Data persists between application sessions
- Files are saved in binary format for efficiency

## 🎯 Key Improvements

This enhanced version includes:

✅ **Proper Code Structure**: Separated classes into individual files with clear responsibilities  
✅ **Encapsulation**: Private fields with getters/setters following Java best practices  
✅ **Error Handling**: Comprehensive input validation and error messages  
✅ **Data Persistence**: Automatic save/load functionality  
✅ **Enhanced Features**: Search, history tracking, statistics, and reporting  
✅ **Better UI**: Professional console interface with clear formatting  
✅ **Date Tracking**: Automatic date management for rentals  
✅ **Late Fee Calculation**: Automatic calculation of late fees  
✅ **Customer Management**: Complete customer tracking system  
✅ **JavaDoc Documentation**: Comprehensive code documentation  

## 📁 Project Structure

```
CarRentalSystem/
├── src/
│   └── carrentalsystem/
│       ├── CarRentalSystem.java    # Main application class
│       ├── Vehicle.java            # Vehicle entity class
│       ├── Customer.java           # Customer entity class
│       ├── Rental.java             # Rental transaction class
│       ├── VehicleService.java     # Vehicle business logic
│       ├── RentalService.java      # Rental business logic
│       ├── CustomerService.java    # Customer business logic
│       ├── DataManager.java        # Data persistence
│       └── InputValidator.java     # Input validation utilities
├── build/                          # Compiled classes
├── dist/                           # Distribution files
├── data/                           # Data files (created at runtime)
├── nbproject/                      # NetBeans project files
├── build.xml                       # Build configuration
└── README.md                       # This file
```

## 🔧 Technical Details

### Data Persistence
- Uses Java Serialization for data storage
- Files stored in `data/` directory:
  - `database.dat`: Unified database file containing all system data (Vehicles, Customers, Rentals)
  - Ensures atomic saves and referential integrity

### System Requirements
- Java Runtime Environment (JRE) 8+

### Input Validation
- All user inputs are validated
- Prevents invalid data entry
- Provides clear error messages
- Handles edge cases gracefully

### Error Handling
- Comprehensive exception handling
- User-friendly error messages
- Graceful degradation on errors
- Data integrity protection

## 🎨 User Interface

The system features a professional console-based interface with:
- Clear menu structure
- Formatted tables and lists
- Color-coded status indicators
- Professional borders and formatting
- Intuitive navigation

## 📝 Sample Data

On first run, the system automatically creates sample vehicles:
- Toyota Camry 2022 (Car) - R350/day
- Ford Explorer 2023 (SUV) - R550/day
- Chevrolet Silverado 2021 (Truck) - R600/day
- Mercedes Sprinter 2022 (Van) - R500/day
- Honda Civic 2023 (Car) - R300/day

## 🔒 Best Practices Implemented

- ✅ Object-Oriented Design
- ✅ Separation of Concerns
- ✅ Service Layer Pattern
- ✅ Data Access Layer
- ✅ Input Validation
- ✅ Error Handling
- ✅ Code Documentation
- ✅ Encapsulation
- ✅ Single Responsibility Principle
- ✅ DRY (Don't Repeat Yourself)

## 🚧 Future Enhancements

Potential improvements for future versions:
- GUI (Graphical User Interface) using JavaFX or Swing
- Database integration (MySQL, PostgreSQL)
- Web-based interface
- Multi-user support with authentication
- Payment processing integration
- Email notifications
- Advanced analytics and charts
- Export to PDF/Excel reports

## 📄 License

This project is provided as-is for educational and commercial use.

## 👨‍💻 Development

### Building from Source
```bash
# Clean and build
ant clean
ant jar

# Run
java -jar dist/CarRentalSystem.jar
```

### Code Style
- Follows Java naming conventions
- Uses meaningful variable and method names
- Comprehensive JavaDoc comments
- Proper code formatting

## 🤝 Contributing

This is a standalone project, but suggestions for improvements are welcome!

## 📞 Support

For issues or questions:
1. Check the documentation in this README
2. Review the JavaDoc comments in the source code
3. Examine the code structure for implementation details

---

**Version**: 2.0  
**Last Updated**: 2026  
**Status**: Production Ready ✅

Enjoy using DriveEasy Car Rental System! 🚗✨

