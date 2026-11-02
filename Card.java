public class Card
{
   protected String name;


   public Card(String n)
   {
      name = n;
   }

   public String getName()
   {
      return name;
   }

   @Override
   public String toString()
   {
      return "Card = " + name;
   }

}
