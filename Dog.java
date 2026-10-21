public class Dog 
{
   private String name;
   private int age;

   public Dog(String name, int age)
   {
      this.name = name;
	  this.age = age;
   }
   public void setName(String name)
   {
	  this.name = name;
   }

   @Override
   public String toString() 
   {
       return "Name: " + name + " Age: " + age;
   }
}
