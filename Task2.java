import java.util.Scanner;

public class Task2 
{
    public static void randomMethod()
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = input.nextLine();
        System.out.print("Enter your age: ");
        int age = input.nextInt();
        System.out.print("enter your weight: ");
        double weight = input.nextDouble();

        System.out.println("User name is " + name + ", age is " + age + ", and weight is " + weight +  "lbs.");
    }
}
