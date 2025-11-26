// Aravinth Sivasenthil
import java.util.*;

public class RentalRecord 
{

    private Vehicle vehicle;
    private Customer customer;
    private LocalDate recordDate;
    private double totalAmount;
    private String recordType;

    public RentalRecord(Vehicle aVehicle, Customer aCustomer, LocalDate aRecordDate, double aTotalAmount, String aRecordType) 
    {
    }

    public Vehicle getVehicle() { return vehicle; }
    public Customer getCustomer() { return customer; }
    public LocalDate getRecordDate() { return recordDate; }
    public double getTotalAmount() { return totalAmount; }
    public String getRecordType() { return recordType; }

    public String toString() 
    {
        return "";
    }
}
// Aravinth Sivasenthil