//Created by James Vanderhyde, 12 April 2011
// Copied from Horstmann Lab Manual

public class Dog implements Speakable
{
   private String name;

   public Dog(String name, int age)
   {
      this.name = name;
   }

   @Override
   public void speak()
   {
      System.out.println("Woof! Woof!");
   }

   @Override
   public String toString()
   {
      return "Dog:  " + name;
   }
}
