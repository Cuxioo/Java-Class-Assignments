public class StudentComparableTest
{
   public static void main(String[] args)
   {
      Student first = new Student("Ava", "Chen", 3.8);
      Student second = new Student("Noah", "Chen", 3.6);

      System.out.println(first.compareTo(second));
   }
}
