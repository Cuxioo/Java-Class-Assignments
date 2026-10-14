import java.util.Scanner;

public class DigitSum {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a number: ");
            long number = input.nextLong();

            int sum = 0;
            while (number != 0) {
                sum += Math.abs(number % 10);
                number /= 10;
            }

            System.out.println(sum);
        }
    }
}
