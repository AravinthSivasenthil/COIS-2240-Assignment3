// Aravinth Sivasenthil
public class PickupTruck extends Vehicle 
{

    private double cargoSize;
    private boolean hasTrailer;

    public PickupTruck(String aMake, String Model, int Year, double CargoSize, boolean HasTrailer) 
    {
    super(Make, Model, Year);
    }

    public String getInfo() 
    {
        return "";
    }

    public double getCargoSize() 
    {
        return cargoSize;
    }

    public boolean getHasTrailer() 
    {
        return hasTrailer;
    }
}
// Aravinth Sivasenthil