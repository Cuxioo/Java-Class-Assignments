import java.util.Scanner;

public class IntegerParser {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        String line = keyboard.nextLine();
        Scanner tokens = new Scanner(line);
        int sum = 0;

        while (tokens.hasNext()) {
            String token = tokens.next();
            try {
                sum += Integer.parseInt(token);
            } catch (NumberFormatException ignored) {
        
            }
        }

        tokens.close();
        System.out.println("The sum of the integers on the line is " + sum + ".");
    }
}
