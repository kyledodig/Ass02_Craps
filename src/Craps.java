import java.util.Random;
import java.util.Scanner;
public class Craps {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        boolean playAgain = true;

        while (playAgain) {
            System.out.println("New Game");

            int die1 = rand.nextInt(6) + 1;
            int die2 = rand.nextInt(6) + 1;
            int sum = die1 + die2;

            System.out.printf("You rolled: %d + %d = %d%n", die1, die2, sum);

            // Case i
            if (sum == 2 || sum == 3 || sum == 12) {
                System.out.println("Craps! You lose.");
            }
            // Case ii
            else if (sum == 7 || sum == 11) {
                System.out.println("Natural! You win!");
            }
            // Case iii
            else {
                int point = sum;
                System.out.println("Point is set to " + point + ".");
                boolean gameOver = false;

                while (!gameOver) {
                    die1 = rand.nextInt(6) + 1;
                    die2 = rand.nextInt(6) + 1;
                    sum = die1 + die2;

                    System.out.printf("Rolling for point... %d + %d = %d%n", die1, die2, sum);

                    if (sum == point) {
                        System.out.println("You made your point! You win!");
                        gameOver = true;
                    } else if (sum == 7) {
                        System.out.println("You rolled a 7. You lose!");
                        gameOver = true;
                    }
                }
            }

            System.out.print("Do you want to play again? (y/n): ");
            String choice = input.nextLine().trim().toLowerCase();

            if (!choice.equals("y")) {
                playAgain = false;
            }

            System.out.println();
        }

        System.out.println("Thanks for playing Craps!");
        input.close();
    }
}