
import java.util.Scanner;

class GuessingGame {

    static String word = "java";

    static void displayClue(int attempt) {

        if (attempt == 1) {
            System.out.println("Clue: It is a programming language.");
        }
        else if (attempt == 2) {
            System.out.println("Clue: It starts with J.");
        }
        else {
            System.out.println("Clue: It has 4 letters.");
        }
    }

    static boolean checkWord(String guess) {

        if (guess.equalsIgnoreCase(word)) {
            return true;
        }
        else {
            return false;
        }
    }

    static void playGame() {

        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 3; i++) {

            System.out.print("Enter your guess: ");
            String guess = sc.nextLine();

            if (checkWord(guess)) {
                System.out.println("Correct! You won.");
                return;
            }
            else {
                System.out.println("Wrong guess!");
                displayClue(i);
            }
        }

        System.out.println("You lost! The word was " + word);
    }

    public static void main(String[] args) {

        System.out.println("Welcome to Word Guessing Game!");
        playGame();

    }
}
