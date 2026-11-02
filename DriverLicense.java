public class DriverLicense extends IDCard
{
    private int ExpirationYear;

    public DriverLicense(String name, int idNumber, int ExpirationYear)
    {
        super(name, idNumber);
        this.ExpirationYear = ExpirationYear;
    }

    @Override
    public String toString()
    {
        return super.toString() + ", Expiration Year" + ExpirationYear;
    }
}