public class Instructor extends Person
{
    private int salary;

    public Instructor(String name, int year, int salary)
    {
        super(name, year);
        this.salary = salary;
    }

    @Override
    public String toString()
    {
        return "Name: " + name + ", Birth Year: " + year + ", Salary: $ " + salary;
    }

    @Override
    public double avgAge()
    {
        return 41;
    }
}
