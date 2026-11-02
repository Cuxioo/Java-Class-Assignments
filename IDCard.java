public class IDCard extends Card
{
    private int idNumber;
    
    public IDCard(String name, int idNumber)
    {
        super(name);
        this.idNumber = idNumber;
    }

    @Override
    public String toString()
    {
        return "ID Card name = " + name + " ID Number" + idNumber;
    }
}