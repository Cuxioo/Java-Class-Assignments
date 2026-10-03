import java.util.Scanner;

public class Average 
{
    public static void main(String[] args) 
    {
        Scanner choice = new Scanner(System.in);
        System.out.print("Enter task 1 or task 2 (1 or 2): ");
        int idk = choice.nextInt();
        if (idk == 1)
        {
            task1();
        }
        else if (idk == 2)
        {
            task2();
        }
    }

    public static void task1()
    {
        int sum = 0, count = 0;
            double average;

            Scanner input = new Scanner(System.in);

            System.out.print("Enter an integer (or quit to finish): ");
            while (input.hasNext())
            {
                String entry = input.next();
                if (entry.equalsIgnoreCase("quit"))
                {
                    break;
                }

                int value;
                try
                {
                    value = Integer.parseInt(entry);
                }
                catch (NumberFormatException exception)
                {
                    System.out.println("Please enter an integer or quit.");
                    System.out.print("Enter an integer (or quit to finish): ");
                    continue;
                }

                count++;
                
                sum += value;
                System.out.println("The sum so far is " + sum);

                System.out.print("Enter an integer (or quit to finish): ");
            }

            System.out.println();
            if (count == 0)
            {
                System.out.println("No values were entered.");
            }
            else
            {
                average = (double)sum / count;
                System.out.printf("The average is %.3f%n", average);
            }

            input.close();
    }

    public static void task2 ()
    {
        Scanner input = new Scanner(System.in);

        while (true)
        {
            System.out.print("Enter the employee's current salary (or quit to finish): ");
            String salaryEntry = input.next();
            if (salaryEntry.equalsIgnoreCase("quit"))
            {
                break;
            }

            double currentSalary;
            try
            {
                currentSalary = Double.parseDouble(salaryEntry);
            }
            catch (NumberFormatException exception)
            {
                System.out.println("Please enter a valid salary or quit.");
                continue;
            }

            System.out.print("Enter the performance rating (Excellent, Good, or Poor): ");
            String rating = input.next();
            double raiseRate;

            if (rating.equalsIgnoreCase("Excellent"))
            {
                raiseRate = 0.06;
            }
            else if (rating.equalsIgnoreCase("Good"))
            {
                raiseRate = 0.04;
            }
            else if (rating.equalsIgnoreCase("Poor"))
            {
                raiseRate = 0.015;
            }
            else
            {
                System.out.println("Please enter Excellent, Good, or Poor.");
                continue;
            }

            double newSalary = currentSalary * (1 + raiseRate);
            System.out.printf("Salary after raise: $%.2f%n", newSalary);
        }

        input.close();
    }
}
