public class SearchingTest
{
   public static void main(String[] args)
   {
      String[] words = {"apple", "banana", "orange"};
      Integer[] numbers = {3, 8, 12, 21};
      Salesperson[] salespeople = {
         new Salesperson("Taylor", "Reed", 450),
         new Salesperson("Alex", "Morgan", 750),
         new Salesperson("Jordan", "Lee", 900)
      };

      System.out.println("String: "
            + Searching.binarySearch(words, "banana"));
      System.out.println("Integer: "
            + Searching.binarySearch(numbers, 12));
      System.out.println("Salesperson: "
            + Searching.binarySearch(salespeople,
                  new Salesperson("Sam", "Parker", 750)));
   }
}
