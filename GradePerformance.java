import java.util.Scanner;

public class GradePerformance {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            String answer;

            do {
                System.out.print("Enter a grade: ");
                int grade = input.nextInt();

                switch (grade / 10) {
                    case 10:
                        if (grade == 100) {
                            System.out.println("Perfect!");
                        } else {
                            System.out.println("Enter a grade between 0 and 100.");
                        }
                        break;
                    case 9:
                        System.out.println("Excellent!");
                        break;
                    case 8:
                        System.out.println("Above average");
                        break;
                    case 7:
                        System.out.println("Average");
                        break;
                    case 6:
                        System.out.println("Below average");
                        break;
                    default:
                        if (grade >= 0 && grade < 60) {
                            System.out.println("Not passing");
                        } else {
                            System.out.println("Enter a grade between 0 and 100.");
                        }
                        break;
                }

                System.out.print("Do you want to check another grade? ");
                answer = input.next();
            } while (answer.equalsIgnoreCase("yes"));
        }
    }
}
