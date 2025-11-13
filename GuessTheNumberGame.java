import java.util.Scanner;
import java.util.Random;

public class GuessTheNumberGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int totalScore = 0; // keeps track of score for all rounds
        int round = 1;      // round counter
        String playAgain;

        System.out.println("🎯 Welcome to the Guess the Number Game! 🎯");
        System.out.println("--------------------------------------------------");

        do {
            System.out.println("\nRound " + round + " begins!");
            int numberToGuess = rand.nextInt(100) + 1; // generates number between 1 and 100
            int attempts = 0;
            int maxAttempts = 7; // you can change this limit
            boolean hasGuessed = false;

            System.out.println("I'm thinking of a number between 1 and 100.");
            System.out.println("You have " + maxAttempts + " attempts to guess it.");

            // loop until user guesses or runs out of attempts
            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                int userGuess = sc.nextInt();
                attempts++;

                if (userGuess == numberToGuess) {
                    System.out.println("🎉 Correct! You guessed the number in " + attempts + " attempts.");
                    hasGuessed = true;
                    // calculate points: fewer attempts = higher points
                    int points = (maxAttempts - attempts + 1) * 10;
                    totalScore += points;
                    System.out.println("You earned " + points + " points this round!");
                    break;
                } else if (userGuess < numberToGuess) {
                    System.out.println("Too low! Try again.");
                } else {
                    System.out.println("Too high! Try again.");
                }
            }

            // if player didn't guess
            if (!hasGuessed) {
                System.out.println("😢 You ran out of attempts. The number was " + numberToGuess + ".");
                System.out.println("You earned 0 points this round.");
            }

            System.out.println("Your total score so far: " + totalScore);

            // ask if the user wants to play again
            System.out.print("\nDo you want to play another round? (yes/no): ");
            playAgain = sc.next().toLowerCase();
            round++;

        } while (playAgain.equals("yes"));

        System.out.println("\n🏁 Game Over!");
        System.out.println("Your final score is: " + totalScore);
        System.out.println("Thanks for playing!");
        sc.close();
    }
}
