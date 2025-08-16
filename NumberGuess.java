
import java.util.Scanner;
import java.util.Random;

public class NumberGuess {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        
        int numberToGuess = rand.nextInt(100) + 1; // 1 to 100
        int numberOfTries = 5;
        boolean hasWon = false;

        System.out.println("🎮 Welcome to the Number Guessing Game!");
        System.out.println("Guess a number between 1 and 100");
        System.out.println("You have " + numberOfTries + " attempts.\n");

        for (int i = 1; i <= numberOfTries; i++) {
            System.out.print("Attempt " + i + ": Enter your guess: ");
            int guess = input.nextInt();

            if (guess == numberToGuess) {
                hasWon = true;
                break;
            } else if (guess < numberToGuess) {
                System.out.println("Too low! Try a higher number.\n");
            } else {
                System.out.println("Too high! Try a lower number.\n");
            }
        }

        if (hasWon) {
            System.out.println("🎉 Congratulations! You guessed the number.");
        } else {
            System.out.println(" You've used all your attempts. The number was: " + numberToGuess);
        }

        input.close();
    }
}