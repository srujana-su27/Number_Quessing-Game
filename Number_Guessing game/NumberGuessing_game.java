import java.util.Random;
import java.util.Scanner;

public class NumberGuessing_game {

    static int numRandom() {
        Random generator = new Random();
        return generator.nextInt(100) + 1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Messages
        String display1 = "You guessed it right :)";
        String display2 = "Sorry, that is not correct :(";
        String display3 = "The correct number is ";
        String greeting1 = "Welcome to the Guessing Game...";
        String greeting2 = "You get 3 chances to guess a number from 1 to 100!";
        String prompt1 = "Would you like to play?";
        String choice1 = "1. Yes";
        String choice2 = "2. No";
        String prompt2 = "Enter your first guess (1-100): ";
        String second = "Enter your second guess: ";
        String last = "Enter your final guess: ";
        String prompt3 = "Would you like to play again?";
        String goodbye2 = "Thanks for playing :)";

        int reply = 0;
        int totalGames = 0;
        int correctGuesses = 0;

        System.out.println(greeting1 + "\n" + greeting2 + "\n");
        System.out.println(prompt1);
        System.out.println(choice1);
        System.out.println(choice2);

        reply = sc.nextInt();

        while (reply == 1) {
            totalGames++; // increment games played

            int numRandom = numRandom();
            boolean correct = false;
            int correctGuess = -1;

            // First guess
            System.out.print(prompt2);
            int numGuess1 = sc.nextInt();
            correctGuess = checkGuess(numGuess1, numRandom, 1);
            if (correctGuess != -1) correct = true;

            // Second guess
            if (!correct) {
                System.out.print(second);
                int numGuess2 = sc.nextInt();
                correctGuess = checkGuess(numGuess2, numRandom, 2);
                if (correctGuess != -1) correct = true;
            }

            // Third guess
            if (!correct) {
                System.out.print(last);
                int numGuess3 = sc.nextInt();
                correctGuess = checkGuess(numGuess3, numRandom, 3);
                if (correctGuess != -1) correct = true;
            }

            // Result
            if (correct) {
                System.out.println("\n" + display1);
                System.out.println("You guessed it correctly on guess #" + correctGuess);
                correctGuesses++; // increment correct guesses
            } else {
                System.out.println("\n" + display2);
                System.out.println(display3 + numRandom + ".");
            }

            // Ask to play again
            System.out.println("\n" + prompt3);
            System.out.println(choice1);
            System.out.println(choice2);
            reply = sc.nextInt();
        }

        // Summary before exit
        System.out.println("\n" + goodbye2);
        System.out.println("Total games played: " + totalGames);
        System.out.println("Total correct guesses: " + correctGuesses);

        sc.close();
    }

    static int checkGuess(int guess, int target, int attempt) {
        if (guess == target) return attempt;
        else if (Math.abs(guess - target) <= 5)
            System.out.println("Very close! But not correct.");
        else if (guess < target)
            System.out.println("Too low, try a bigger number.");
        else
            System.out.println("Too high, try a smaller number.");
        return -1;
    }
}
