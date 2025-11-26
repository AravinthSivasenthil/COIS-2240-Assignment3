// Aravinth Sivasenthil
public class Car extends Vehicle implements Rentable {
    private int numSeats;

   // Constructor
    public Car(String make, String model, int year, int numSeats) {
        super(make, model, year);
        if (numSeats <= 0) {
            this.numSeats = 4;
        } else {
            this.numSeats = numSeats;
        }
    }

    // Getter for number of seats
    public int getNumSeats() {
        return numSeats;
    }
    
    // Override getInfo to include number of seats
    public String getInfo() {
        return "|\tCar" + super.getInfo() + "\t" + numSeats + " seats |";
    }

    // The rent vehicle method changes status to Rented if available
    public void rentVehicle() {
        if (getStatus() == Status.Available) {
            setStatus(Status.Rented);
            System.out.println("Car " + getLicensePlate() + " has been rented.");
        } 
        else {
            System.out.println("Car " + getLicensePlate() + " is not available for rent.");
        }
    }
    // The return vehicle method changes status back to Available if rented
    public void returnVehicle() {
        if (getStatus() == Status.Rented) {
            setStatus(Status.Available);
            System.out.println("Car " + getLicensePlate() + " has been returned.");
        }
    }
}
// Aravinth Sivasenthil