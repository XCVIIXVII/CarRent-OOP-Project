// Class: Car
// Represents a car in the rental system with private attributes and methods demonstrating encapsulation

public class Car {

    // Private attributes
    private String brand;
    private String model;
    private String plateNumber;
    private int year;
    private double dailyRate;
    private boolean available;
    private double mileage;

    // Default constructor
    public Car() {
        this.brand = "Unknown";
        this.model = "Unknown";
        this.plateNumber = "N/A";
        this.year = 0;
        this.dailyRate = 0.0;
        this.available = true;
        this.mileage = 0.0;
    }

    // Parameterized constructor
    public Car(String brand, String model, String plateNumber, int year, double dailyRate, boolean available, double mileage) {
        this.brand = brand;
        this.model = model;
        this.plateNumber = plateNumber;
        this.year = year;
        this.dailyRate = dailyRate;
        this.available = available;
        this.mileage = mileage;
    }

    // ===== Getters and Setters =====
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getPlateNumber() { return plateNumber; }
    public void setPlateNumber(String plateNumber) { this.plateNumber = plateNumber; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public double getDailyRate() { return dailyRate; }
    public void setDailyRate(double dailyRate) { this.dailyRate = dailyRate; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public double getMileage() { return mileage; }
    public void setMileage(double mileage) { this.mileage = mileage; }

    // ===== Additional Methods =====
    // Calculate total rental cost for given number of days
    public double calculateRentalCost(int days) {
        return dailyRate * days;
    }

    // Toggle availability of the car
    public void toggleAvailability() {
        available = !available;
    }

    // Display car details as a string
    public String getCarDetails() {
        return "Brand: " + brand + "\n" +
                "Model: " + model + "\n" +
                "Plate Number: " + plateNumber + "\n" +
                "Year: " + year + "\n" +
                "Daily Rate: RM " + dailyRate + "\n" +
                "Available: " + (available ? "Yes" : "No") + "\n" +
                "Mileage: " + mileage + " km";
    }
}