public abstract class Person 
{
    protected String name;
    protected int year;

    public Person(String name, int year)
    {
        this.name = name;
        this.year = year;
    }

    @Override 
    public String toString()
    {
        return "Name: " + name + ", Birth Year: " + year;
    }

    public abstract double avgAge();
}
