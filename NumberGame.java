import java.util.Random;
import java.util.Scanner;

public class NumberGame {

public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    Random random = new Random();

    int totalScore = 0;
    String playAgain;

    System.out.println("===== NUMBER GUESSING GAME =====");

    do {
        int number = random.nextInt(100) + 1;
        int attempts = 0;
        int maxAttempts = 7;
        boolean guessed = false;

        System.out.println("\nGuess a number between 1 and 100.");
        System.out.println("You have 7 attempts!");

        while (attempts < maxAttempts) {

            System.out.print("\nEnter your guess: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number!");
                sc.next();
                continue;
            }

            int guess = sc.nextInt();
            attempts++;

            if (guess < 1 || guess > 100) {
                System.out.println("Enter a number between 1 and 100.");
                continue;
            }

            if (guess == number) {
                System.out.println("Congratulations! You guessed correctly!");
                guessed = true;

                int score = (maxAttempts - attempts + 1) * 10;
                totalScore += score;

                System.out.println("Attempts Used: " + attempts);
                System.out.println("Round Score: " + score);
                break;

            } else if (guess < number) {
                System.out.println("Too Low! Try Again.");

            } else {
                System.out.println("Too High! Try Again.");
            }
        }

        if (!guessed) {
            System.out.println("\nSorry! You couldn't guess the number.");
            System.out.println("Correct Number was: " + number);
        }

        System.out.print("\nDo you want to play again? (yes/no): ");
        playAgain = sc.next();

    } while (playAgain.equalsIgnoreCase("yes"));

    System.out.println("\n===== GAME OVER =====");
    System.out.println("Your Total Score: " + totalScore);
    System.out.println("Thank you for playing!");

    sc.close();
}

}