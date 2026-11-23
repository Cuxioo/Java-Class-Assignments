public class SalespersonSortingTest
{
   public static void main(String[] args)
   {
      Salesperson[] salespeople = {
         new Salesperson("Alex", "Morgan", 750),
         new Salesperson("Taylor", "Reed", 450),
         new Salesperson("Jordan", "Lee", 900)
      };

      Sorting.selectionSort(salespeople);

      for (Salesperson salesperson : salespeople)
         System.out.println(salesperson);
   }
}
