// Aravinth Sivasenthil
import java.time.LocalDate;

public class RentalSystem {
    private RentalHistory rentalHistory;
    private List<Vehicle> vehicles = new ArrayList<>();

    public RentalSystem(){
        rentalHistory = new RentalHistory();
    }
    // Adds a vehicle if its license plate doesn't already exist
    public boolean addVehicle(Vehicle vehicle) {
        for (Vehicle v : vehicles) {
            if (v.getLicensePlate().equals(vehicle.getLicensePlate())) {
                return false;
            }
        }	
        vehicles.add(vehicle);
        return true;
    }
    
    // Rents an available vehicle and records the customer's name
    public boolean rentVehicle(Vehicle aVehicle, Customer aCustomer, LocalDate aRentDate, double aAmount) {
        if (aVehicle == null || aCustomer == null || aRentDate == null || aAmount <= 0) {
            return false;
        }

        if (aVehicle.getStatus() == Vehicle.Status.Available) {
            aVehicle.setStatus(Vehicle.Status.Rented);

            return true;
        }

        return false;
    }
    
    // Returns a rented vehicle and removes its record
    public boolean returnVehicle(Vehicle aVehicle, Customer aCustomer, LocalDate aReturnDate, double aExtraFees) {
        if (aVehicle == null || aCustomer == null || aReturnDate == null) {
            return false; // invalid input
        }

        if (aVehicle.getStatus() == Vehicle.Status.Rented) {
            aVehicle.setStatus(Vehicle.Status.Available);

            return true;
        }

        return false;
    }
    
    // Displays available vehicles
    public void displayAvailableVehicles() {
    	
        System.out.println("|\tType\t|\tPlate\t|\tmake\t|\tModel\t|\tYear\t|\tAvailability\t|");
        for(Vehicle v : vehicles) {
        	v.setStatus(Vehicle.Status.Available);
        	System.out.println(v.getInfo());
        }
    }
}
// Aravinth Sivasenthil