public class Fib 
{
    public static int fib(int n)
    {
        System.out.println("Now in control is fib(" + n + ")");
        if (n == 0)
        {
            return 0;
        }

        if(n == 1)
        {
            return 1;
        }

        return fib(n - 1) + fib(n - 2);
    }
    
}