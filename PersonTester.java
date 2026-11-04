/**
   This class tests the Person, Student, and Instructor classes.
*/
public class PersonTester
{
   public static void main(String[] args)
   {
      Student s = new Student("Sylvia", 1979, "Computer Science");
      Instructor e = new Instructor("Edgar", 1969, 65000);
      System.out.println(s);
      System.out.println("Expected: name=Sylvia,birthYear=1979,major=Computer Science");
      System.out.println(e);
      System.out.println("Expected: name=Edgar,birthYear=1969,salary=65000.0");
      System.out.println("Average student age=" + s.avgAge());
      System.out.println("Expected: Average student age=19.0");
      System.out.println("Average instructor age=" + e.avgAge());
      System.out.println("Expected: Average instructor age=41.0");
   }
}
