public class Student implements Comparable<Student>
{
   private final String firstName;
   private final String lastName;
   private final double gpa;

   public Student(String firstName, String lastName, double gpa)
   {
      this.firstName = firstName;
      this.lastName = lastName;
      this.gpa = gpa;
   }

   public String getName()
   {
      return firstName + " " + lastName;
   }

   public double getGpa()
   {
      return gpa;
   }

   @Override
   public int compareTo(Student other)
   {
      int byLastName = lastName.compareTo(other.lastName);
      if (byLastName != 0)
      {
         return byLastName;
      }

      return firstName.compareTo(other.firstName);
   }

   @Override
   public String toString()
   {
      return getName() + " (GPA: " + gpa + ")";
   }
}
