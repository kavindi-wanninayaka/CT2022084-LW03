package Q12;

import java.util.Scanner;

public class WordReplacer {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Get sentence
        System.out.print("Enter a sentence: ");
        String sentence = input.nextLine();

        // Get word to replace
        System.out.print("Enter the word to replace: ");
        String oldWord = input.nextLine();

        // Get replacement word
        System.out.print("Enter the replacement word: ");
        String newWord = input.nextLine();

        // Replace words
        String updatedSentence = sentence.replace(oldWord, newWord);

        // Display result
        System.out.println("\nUpdated sentence:");
        System.out.println(updatedSentence);

        input.close();
    }
}