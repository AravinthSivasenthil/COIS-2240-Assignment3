// Aravinth Sivasenthil
public class Minibus extends Vehicle implements Rentable {
    private boolean isAccessible;

    // Constructor
    public Minibus(String make, String model, int year, boolean isAccessible) {
        super(make, model, year);
        this.isAccessible = isAccessible;
    }
    
    // Getter for accessibility
    public boolean getIsAccessible() {
        return isAccessible;
    }
    
    // Override getInfo to include accessibility status
    public String getInfo() {
        return "|\tMinibus" + super.getInfo() + "\tAccessible: " + (isAccessible ? "Yes" : "No");
    }

    // The rent vehicle method changes status to Rented if available
    public void rentVehicle() {
        if (getStatus() == Status.Available) {
            setStatus(Status.Rented);
            System.out.println("Minibus " + getLicensePlate() + " has been rented.");
        } else {
            System.out.println("Minibus " + getLicensePlate() + " is not available for rent.");
        }
    }

    // The return vehicle method changes status back to Available if rented
    public void returnVehicle() {
        if (getStatus() == Status.Rented) {
            setStatus(Status.Available);
            System.out.println("Minibus " + getLicensePlate() + " has been returned.");
        }
    }
}
// Aravinth Sivasenthil