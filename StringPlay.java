public class StringPlay 
{
   public static String wholeName = "James Paterson";
   int length = wholeName.length();
   String firstName = wholeName.substring(0, 5);
   String lastName =  wholeName.substring(6);
   String uppercase = wholeName.toUpperCase();
   
   public static void randomMethod()
   {
     wholeName = wholeName.substring(0,1).concat(". " + wholeName.substring(6).toUpperCase());
     System.out.println(wholeName);
   }
}
