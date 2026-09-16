//Lab 4 Assignment
import java.util.Scanner;

public class Distance

{
    public static void main (String[] args)
    {
        // declare coordinates of two points, x1, y1, x2, y2
        int x1;
        int y1;
        int x2;
        int y2;
        // declare the distance variable between the points
        Scanner input = new Scanner(System.in);
        System.out.println("Type in coordinates (x1, y1) (x2,y2)");
        // // Read in the coordinates of the two points
        x1 = input.nextInt();
        y1 = input.nextInt();
        x2 = input.nextInt();
        y2 = input.nextInt();

        // // Compute the distance and print it out
        double squareOne = Math.pow(x1 - x2, 2);
        double squareTwo = Math.pow(y1 - y2, 2);
        double totalDistance = squareOne + squareTwo;
        double finalAnswer = Math.sqrt(totalDistance);

        input.close();
        System.out.println("The distance between your 2 coordinates are: " + finalAnswer);

        System.out.print("Random Dice Roll: ");
        Dice.randomMethod();
    }
}
