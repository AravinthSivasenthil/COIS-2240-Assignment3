// Aravinth Sivasenthil
import java.util.Scanner;

public class VehicleRentalApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RentalSystem rentalSystem = new RentalSystem();

        while (true) {
            System.out.println("\n Vehicle Rental Menu");
            System.out.println("1: Add Vehicle");
            System.out.println("2: Rent Vehicle");
            System.out.println("3: Return Vehicle");
            System.out.println("4: Display Available Vehicles");
            System.out.println("5: Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Select vehicle type: 1: Car, 2: Minibus");
                    int vehicles = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter license plate: ");
                    String plate = sc.nextLine();

                    System.out.print("Enter make: ");
                    String make = sc.nextLine();

                    System.out.print("Enter model: ");
                    String model = sc.nextLine();

                    System.out.print("Enter year: ");
                    int year = sc.nextInt();
                    sc.nextLine();

                    Vehicle vehicle;

                    if (vehicles == 1) {
                        System.out.print("Enter number of seats: ");
                        int numSeats = sc.nextInt();
                        sc.nextLine();
                        vehicle = new Car(make, model, year, numSeats);
                    } 
                    else {
                        System.out.print("Is it accessible? (true/false): ");
                        boolean isaccessible = sc.nextBoolean();
                        sc.nextLine();
                        vehicle = new Minibus(make, model, year, isaccessible);
                    }

                    vehicle.setLicensePlate(plate);
                    if (rentalSystem.addVehicle(vehicle)) {
                        System.out.println("Vehicle added successfully.");
                    } 
                    else {
                        System.out.println("Error: Vehicle with this plate already exists.");
                    }
                    break;

                case 2:
                    System.out.print("Enter license plate: ");
                    String rentPlate = sc.nextLine();
                    System.out.print("Enter customer name: ");
                    String customerName = sc.nextLine();

                    if (rentalSystem.rentVehicle(rentPlate, customerName)) {
                        System.out.println("Vehicle rented successfully.");
                    } 
                    else {
                        System.out.println("Error: Vehicle not available or not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter license plate: ");
                    String returnPlate = sc.nextLine();

                    if (rentalSystem.returnVehicle(returnPlate)) {
                        System.out.println("Vehicle returned successfully.");
                    } else {
                        System.out.println("Error: Vehicle not rented or not found.");
                    }
                    break;

                case 4:
                    rentalSystem.displayAvailableVehicles();
                    break;

                case 5:
                    System.out.println("Successfully Exited System");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice try again.");
            }
        }
    }
}
// Aravinth Sivasenthil