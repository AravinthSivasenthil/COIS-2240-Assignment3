// Aravinth Sivasenthil
public abstract class Vehicle {
    private String licensePlate;
    private String make;
    private String model;
    private int year;
    private Status status;

    public enum Status {
        Available, Held, Rented, UnderMaintenance, OutOfService
    }

    // Constructor
    public Vehicle(String make, String model, int year) {
        this.make = formatString(make);
        this.model = formatString(model);
        this.year = year;
        this.status = Status.Available;
        this.licensePlate = "";
    }

    // Default constructor
    public Vehicle() {
        this("Default", "Vehicle", 2000);
    }

    // Helper method for formatting
    private String formatString(String input) {
        if (input == null || input.isEmpty()) return "";
        return input.substring(0, 1).toUpperCase() + input.substring(1).toLowerCase();
    }

    // Setters & Getters
    public void setLicensePlate(String plate) {
        this.licensePlate = plate.toUpperCase();
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    // Abstract getInfo
    public String getInfo() {
        return "\t|\t" +  licensePlate + "\t|\t" + make + "\t|\t" + model + "\t|\t" + year + "\t|\t" + status + "\t|";
    }
}
// Aravinth Sivasenthil