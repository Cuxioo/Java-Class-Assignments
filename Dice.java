import java.util.Random;

public class Dice 
{
    public static void randomMethod()
    {
        Random rand = new Random();
        int randomRoll = rand.nextInt(6) + 1;

        System.out.println(randomRoll);
    }
}
