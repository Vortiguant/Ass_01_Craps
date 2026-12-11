import java.util.Random;
import java.util.Scanner;

public class Craps {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();
        boolean playAgain;
        do {
            int firstRoll = rollDice(random);
            if (firstRoll == 2 || firstRoll == 3 || firstRoll == 12) {
                System.out.println("You crapped out and lost.");
            } else if (firstRoll == 7 || firstRoll == 11) {
                System.out.println("You rolled a natural and won.");
            } else {
                int point = firstRoll;
                System.out.println("The point is " + point + ".");
                int sum = 0;
                while (sum != point && sum != 7) {
                    sum = rollDice(random);
                    if (sum == point) {
                        System.out.println("You made the point and won.");
                    } else if (sum == 7) {
                        System.out.println("You rolled a seven and lost.");
                    } else {
                        System.out.println("Still trying for the point of " + point + ".");
                    }
                }
            }
            playAgain = askToReplay(input);
        } while (playAgain);
    }

    private static int rollDice(Random random) {
        int first = random.nextInt(6) + 1;
        int second = random.nextInt(6) + 1;
        int sum = first + second;
        System.out.printf("Die 1: %d, Die 2: %d, Sum: %d%n", first, second, sum);
        return sum;
    }

    private static boolean askToReplay(Scanner input) {
        while (true) {
            System.out.print("Play again? [Y/N]: ");
            if (!input.hasNextLine()) {
                return false;
            }
            String answer = input.nextLine().trim();
            if (answer.equalsIgnoreCase("Y")) {
                return true;
            }
            if (answer.equalsIgnoreCase("N")) {
                return false;
            }
            System.out.println("Please enter Y or N.");
        }
    }
}
