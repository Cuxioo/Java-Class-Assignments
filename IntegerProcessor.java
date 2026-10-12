import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class IntegerProcessor {
    public static void main(String[] args) throws FileNotFoundException {
        ArrayList<Integer> integers = new ArrayList<>();

        try (Scanner input = new Scanner(new File("intList.txt"))) {
            while (input.hasNextInt()) {
                integers.add(input.nextInt());
            }
        }

        Iterator<Integer> iterator = integers.iterator();
        int sum = 0;

        while (iterator.hasNext()) {
            int number = iterator.next();
            System.out.println(number);
            sum += number;
        }

        if (!integers.isEmpty()) {
            System.out.println("Average: " + (double) sum / integers.size());
        }
    }
}
