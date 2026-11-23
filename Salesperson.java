// *******************************************************
// Salesperson.java
//
// Represents a sales person who has a first name, last
// name, and total number of sales.
// *******************************************************
public class Salesperson implements Comparable<Salesperson>
{
	private String firstName, lastName;
	private int totalSales;
	//------------------------------------------------------
	// Constructor: Sets up the sales person object with
	// the given data.
	//------------------------------------------------------
	public Salesperson (String first, String last, int sales)
	{
		firstName = first;
		lastName = last;
		totalSales = sales;
	}
	//-------------------------------------------
	// Returns the sales person as a string.
	//-------------------------------------------
	public String toString()
	{
		return lastName + ", " + firstName + ": \t" + totalSales;
	}
	//-------------------------------------------
	// Returns true if the sales people have
	// the same name.
	//-------------------------------------------
	@Override
	public boolean equals (Object other)
	{
		if (this == other)
			return true;
		if (!(other instanceof Salesperson))
			return false;

		Salesperson salesperson = (Salesperson) other;
		return firstName.equals(salesperson.firstName)
				&& lastName.equals(salesperson.lastName);
	}

	@Override
	public int hashCode()
	{
		return 31 * firstName.hashCode() + lastName.hashCode();
	}

	@Override
	public int compareTo(Salesperson other)
	{
		return Integer.compare(totalSales, other.totalSales);
	}
	//-------------------------
	// First name accessor.
	//-------------------------
	public String getFirstName()
	{return firstName;
	}
	//-------------------------
	// Last name accessor.
	//-------------------------
	public String getLastName()
	{
		return lastName;
	}
	//-------------------------
	// Total sales accessor.
	//-------------------------
	public int getSales()
	{
		return totalSales;
	}
}