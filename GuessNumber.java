import java.util.Random;
import java.util.Scanner;

public class GuessNumber {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner ob = new Scanner(System.in);

        int secretNumber = random.nextInt(100) +1;
        int guess;
        System.out.println("Welcome to Guess the Number!");
        do {
            System.out.print("Enter your guess: ");
            guess = ob.nextInt();

            if (guess > secretNumber) {
                System.out.println("Too high! Try again.");
            } else if (guess < secretNumber) {
                System.out.println("Too low! Try again.");
            } else {
                System.out.println("Congratulations! You guessed the correct number.");
            }

        } while (guess != secretNumber);

    }
}