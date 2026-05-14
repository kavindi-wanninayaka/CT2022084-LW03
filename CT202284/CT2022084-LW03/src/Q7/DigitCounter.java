package Q7;

import java.util.Scanner;

public class DigitCounter {

    // Method to count digits
    public static int countDigits(String number) {
        return number.length();
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String number;

        while (true) {

            System.out.print("Enter an integer: ");
            number = input.next();

            // Stop if the number is negative
            if (number.startsWith("-")) {
                break;
            }

            int digits = countDigits(number);

            System.out.println("Number of digits: " + digits);
        }

        System.out.println("Program terminated.");

        input.close();
    }
}