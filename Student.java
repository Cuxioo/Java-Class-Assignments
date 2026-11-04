public class Student extends Person
{
    private String major;

    public Student(String name, int year, String major)
    {
        super(name, year);
        this.major = major;
    }

    @Override
    public String toString()
    {
        return "Name: " + name + ", Birth Year: " + year + ", Major: " + major;
    }

    @Override
    public double avgAge()
    {
        return 19;
    }
}
