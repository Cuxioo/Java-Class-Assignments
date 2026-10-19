import java.util.Scanner;

public class Sales
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of salespeople: ");
        int salespersonCount = input.nextInt();
        while (salespersonCount <= 0)
        {
            System.out.print("Enter a positive number of salespeople: ");
            salespersonCount = input.nextInt();
        }

        double[] sales = new double[salespersonCount];
        for (int i = 0; i < sales.length; i++)
        {
            System.out.print("Enter sales for salesperson " + (i + 1) + ": ");
            sales[i] = input.nextDouble();
        }

        double total = 0;
        for (int i = 0; i < sales.length; i++)
        {
            total += sales[i];
        }

        System.out.println("\nSalesperson Sales");
        System.out.println("------------------");
        for (int i = 0; i < sales.length; i++)
        {
            System.out.println((i + 1) + "             " + sales[i]);
        }

        System.out.println("Total sales: " + total);
        System.out.println("Average sale: " + (total / sales.length));
    }
}
