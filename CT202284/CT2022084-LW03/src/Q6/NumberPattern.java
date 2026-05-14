package Q6;

public class NumberPattern {

    public static void main(String[] args) {

        // Loop from 10 to 49
        for (int i = 10; i <= 49; i++) {

            // Print numbers
            System.out.print(i + " ");

            // Move to next line after every 10 numbers
            if (i % 10 == 9) {
                System.out.println();
            }
        }
    }
}
