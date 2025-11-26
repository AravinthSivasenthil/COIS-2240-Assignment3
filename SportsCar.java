// Aravinth Sivasenthil
public final class SportCar extends Car 
{

    private int horsepower;
    private boolean hasTurbo;

    public SportCar(String Make, String Model, int Year, int NumSeats, int Horsepower, boolean HasTurbo) {
    super(Make, Model, Year, NumSeats);
    }

    public String getInfo() 
    {
        return "";
    }

    public int getHorsepower() 
    {
        return horsepower;
    }

    public boolean getHasTurbo() 
    {
        return hasTurbo;
    }
}
// Aravinth Sivasenthil