import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();

    public static void main(String[] args){
        System.out.println("============================");
        System.out.println("   NUMBER GUESSING GAME     ");
        System.out.println("============================");

        int totalScore = 0;
        int rounds = 0;

        while (true) {
            rounds++;
            System.out.println("\n---Round " + rounds + "---");
            int score = playRound();
            totalScore += score;

            System.out.println("\nPlay another round? (yes/no): ");
            String choice = sc.nextLine().trim().toLowerCase();
            if (!choice.equals("yes")) {
                break;
            }
        }

        System.out.println("\n======================================");
        System.out.println("      GAME OVER!");
        System.out.println("      Total Rounds : " +rounds);
        System.out.println("      Total Score: " +totalScore);
        System.out.println("========================================");
    }

    static int playRound() {
        int numberToGuess = rand.nextInt(100) + 1;
        int maxAttempts = 7;
        int attemptUsed = 0;
        int score = 0;

        System.out.println("Guess the number between 1 and 100.");
        System.out.println("You have " + maxAttempts + " attempts.");

        while(attemptUsed < maxAttempts) {
            System.out.println("Enter your Guess: ");
            int guess;

            try{
                guess = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

            attemptUsed++;

            if (guess == numberToGuess) {
                score = maxAttempts - attemptUsed + 1;
                System.out.println("Correct!! You guessed it in " + attemptUsed + "attempt(s).");
                System.out.println("Points earned this round: " + score);
                return score;
            } else if (guess < numberToGuess) {
                System.out.println("Too Low! Attempts left: " + (maxAttempts - attemptUsed));
            } else {
                System.out.println("Too High!! Attempts left: " + (maxAttempts - attemptUsed));
            }
        }

        System.out.println("Out of Attempts ! The number was: "+ numberToGuess);
        return 0 ;
    }
}

