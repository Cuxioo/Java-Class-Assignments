import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class LineNumber {
    public static void main(String[] args) {
        boolean useLastNumber = args.length > 0 && args[0].equalsIgnoreCase("last");

        try (Scanner input = new Scanner(new File("test.txt"));
             PrintWriter output = new PrintWriter("outputNumber.txt")) {
            while (input.hasNextLine()) {
                String line = input.nextLine();
                Scanner numbers = new Scanner(line);
                Integer selectedNumber = null;

                while (numbers.hasNextInt()) {
                    int number = numbers.nextInt();
                    if (selectedNumber == null || useLastNumber) {
                        selectedNumber = number;
                    }
                }

                numbers.close();
                if (selectedNumber != null) {
                    output.println(selectedNumber);
                }
            }
        } catch (FileNotFoundException exception) {
            System.out.println("Could not open test.txt or outputNumber.txt");
        }
    }
}
