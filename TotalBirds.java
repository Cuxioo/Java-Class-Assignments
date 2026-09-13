import java.util.Scanner;

public class TotalBirds
{
// -------------------------------------------------
// calculate the total number of birds
// -------------------------------------------------
    public static void main (String[] args)
    {
        Scanner scnr = new Scanner(System.in);
        int userNum;
        System.out.println("Enter the number of robins:");
        int robinNum = scnr.nextInt();
        /* Type your code here: Ask user to enter the number of
        canaries */
        System.out.print("Enter the number of canaries: ");
        int canariesNum = scnr.nextInt();
        /* Type your code here: Print out the total number of
        robins and canaries, for example:
        10 robins plus 13 canaries are 23 birds */
        userNum = robinNum + canariesNum;

        System.out.println("There are " + robinNum + " robins and " + canariesNum + " canaries so there are " + userNum + " birds.");

        Task2.randomMethod();
    }
}