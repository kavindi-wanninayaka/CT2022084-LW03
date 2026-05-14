package Q11;

import java.util.Random;
import java.util.Scanner;

public class GuessingGame {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random random = new Random();

        // Generate random number between 1 and 100
        int secretNumber = random.nextInt(100) + 1;

        int guess;

        System.out.println("Guess the number between 1 and 100");

        // Repeat until correct guess
        do {

            System.out.print("Enter your guess: ");
            guess = input.nextInt();

            if (guess < secretNumber) {
                System.out.println("Higher!");
            }
            else if (guess > secretNumber) {
                System.out.println("Lower!");
            }
            else {
                System.out.println("Correct! You guessed the number.");
            }

        } while (guess != secretNumber);

        input.close();
    }
}