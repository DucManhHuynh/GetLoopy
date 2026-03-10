import java.util.Random;
import java.util.Scanner;

public class PartCTask8 {
    public static void main(String[] args) {
        Random rnd = new Random();
        Scanner scanner = new Scanner(System.in);
        String playAgain;

        do
        {
            int rollCount = 0;
            int die1, die2, die3, sum;

            System.out.printf("\n%6s   %-6s%-6s%-6s%-6s%n", "Roll", "Die1", "Die2", "Die3", "Sum");
            System.out.println("------------------------------------------------");

            while (true)
            {
                rollCount++;

                die1 = rnd.nextInt(6) + 1;
                die2 = rnd.nextInt(6) + 1;
                die3 = rnd.nextInt(6) + 1;

                sum = die1 + die2 + die3;

                System.out.printf("%6d   %-6d%-6d%-6d%-6d%n", rollCount, die1, die2, die3, sum);

                if (die1 == die2 && die2 == die3)
                {
                    System.out.println("\nTriple rolled! All dice match.");
                    break;
                }
            }

            do
            {
                System.out.print("\nDo you want to roll again (y/n): ");
                playAgain = scanner.nextLine();

                if (!playAgain.equalsIgnoreCase("y") && !playAgain.equalsIgnoreCase("n"))
                {
                    System.out.println("Invalid input. Enter y or n.");
                }

            } while (!playAgain.equalsIgnoreCase("y") && !playAgain.equalsIgnoreCase("n"));

        } while (playAgain.equalsIgnoreCase("y"));

    }
}
