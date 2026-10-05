// ************************************************************
// Guess.java
//
// Play a game where the user guesses a number from 1 to 10
//
// ************************************************************
import java.util.*;
public class Guess
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        boolean running = true;
        while(running)
        {
            System.out.println("Pick either Task 1:(1) or Task 2:(2) or Quit: (3)");
            int choice = input.nextInt();
            if(choice == 1)
            {
                task1();
            }
            else if(choice == 2)
            {
                task2();
            }
            else if(choice == 3)
            {
                running = false;
            }
            else
            {
                System.out.println("Invalid Choice!");
            }
        }
        input.close();
    }

    public static void task1()
    {
        Random rand = new Random();
        Scanner input = new Scanner(System.in);
        int numToGuess = rand.nextInt(11); //Number the user tries to guess
        int guess; //The user's guess
        boolean running = true;
        int tries = 0;
        //generate a random number to guess
        while (running) //keep going as long as the guess is wrong
        {
            //print message asking user to enter a guess
            System.out.print("Guess the number: ");
            //read in guess
            guess = input.nextInt();
            //check if the guess is right
            if(guess > numToGuess)
            {
                System.out.println("You guessed too high!");
                tries++;
            }
            else if(guess < numToGuess)
            {
                System.out.println("You guessed too low!");
                tries++;
            }
            else
            {
                System.out.println("You got it correct in " + tries + " guesses!");
                running = false;
            }
        }
        //print message saying guess is right
    }

    public static void task2()
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Say a phrase: ");
        String phrase = input.nextLine();
        String revString = "";
        for(int i = 0; i < phrase.length(); i++)
        {
            revString += phrase.charAt(phrase.length() - 1 - i);
        }

        System.out.println("Your reverse sentence is: " + revString);
    }
}