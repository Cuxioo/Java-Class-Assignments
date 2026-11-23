public class SpeakableTest
{
   public static void main(String[] args)
   {
      Speakable[] animals = {
         new Dog("Rex", 4),
         new Dog("Buddy", 2),
         new Cat("Mittens"),
         new Cat("Whiskers")
      };

      for (Speakable animal : animals)
      {
         animal.speak();
      }


      //My Answers 
      // This is a polymorphic array because it holds different classes that implement Speakable.
      // Polymorphism is implemented through an interface
   }
}
