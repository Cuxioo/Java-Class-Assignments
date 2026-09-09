// ************************************************************
// Circle.java
//
// Print the area of a circle with two different radii
// ************************************************************
public class Circle
{
    public static void main(String[] args)
    {
        //YOUR WORK here: define a constant variable named PI with //value 3.1415926
        final double PI = 3.1415925;
        //Your work here: Read in the radius of the first circle
        double firstRadius = 2.5;
        double secondRadius = 5.0;
        //Your work here: compute the area of the first circle
        double firstArea = PI * (Math.pow(firstRadius, 2));
        double secondArea = PI * (Math.pow(secondRadius, 2));
        //Your work here: print out the area of the first circle
        System.out.printf("%.1f%n", firstArea);
        System.out.printf("%.1f%n", secondArea);
        //Your work here: repeat the above, read in the radius and compute the area for the second circle
        //Your work here: compute the ratio between the two
        double ratio = firstArea / secondArea;
        System.out.println("The ratio between the first area and second area is: " + ratio);
        //circles’ areas

        StringPlay.randomMethod();
    }
}