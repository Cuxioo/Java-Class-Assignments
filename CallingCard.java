public class CallingCard extends Card
{
    private long number;
    private int pin;

    public CallingCard(String name, long number, int pin)
    {
        super(name);
        this.number = number;
        this.pin = pin;
    }

    @Override
    public String toString()
    {
        return "Calling Card name: " + name + " number: " + number + ", pin: " + pin;
    }
}
