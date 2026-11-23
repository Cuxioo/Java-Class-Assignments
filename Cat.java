//Created by James Vanderhyde, 12 April 2011
// Copied from Horstmann Lab Manual

public class Cat implements Speakable
{
   private String name;

   public Cat(String name)
   {
      this.name = name;
   }

   @Override
   public void speak()
   {
      System.out.println("Meow! Meow!");
   }

   @Override
   public String toString()
   {
      return "Cat:  " + name;
   }
}
