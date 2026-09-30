public class Weather 
{
    public static void weatherMethod(int x)
    {
        if (x < 20 || x > 80)
        {
            System.out.println("Stay Inside!");
        }
        else if (x <= 40 && x >= 20 ) 
        {
            System.out.println("You should go Skiing!");
        }
        else if (x <= 60 && x >= 41)
        {
            System.out.println("You should go hiking!");
        }
        else
        {
            System.out.println("Go swimming!");
        }
    }
}
