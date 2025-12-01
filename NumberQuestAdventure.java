/*
Number Quest Adventure
A fully unique number guessing game program for academic submission.
Designed with original logic, structure, and variable flow.
*/

import java.util.Scanner;
import java.util.Random;

public class NumberQuestAdventure {


public static void main(String[] args) {

    Scanner input = new Scanner(System.in);
    Random generator = new Random();

    System.out.println("========== NUMBER QUEST ADVENTURE ==========");
    System.out.print("Enter your player name: ");
    String username = input.nextLine();

    System.out.println("\nWelcome, " + username + "!");
    System.out.println("Choose your challenge mode:");
    System.out.println("1. Beginner (10 chances)");
    System.out.println("2. Explorer (7 chances)");
    System.out.println("3. Expert (5 chances)");
    System.out.println("============================================");

    int mode, tries = 0;

    while (true) {
        System.out.print("Select mode (1-3): ");
        mode = input.nextInt();

        if (mode == 1) {
            tries = 10;
            break;
        } else if (mode == 2) {
            tries = 7;
            break;
        } else if (mode == 3) {
            tries = 5;
            break;
        } else {
            System.out.println("Invalid selection. Try again.");
        }
    }

    int secret = generator.nextInt(100) + 1;
    boolean success = false;

    System.out.println("\nA secret number between 1 and 100 has been set.");
    System.out.println("You must find it within " + tries + " attempts.");
    System.out.println("============================================");

    for (int round = 1; round <= tries; round++) {

        System.out.print("Attempt " + round + ": Enter your guess: ");
        int guess = input.nextInt();

        if (guess == secret) {
            System.out.println("\nCongratulations, " + username + "!");
            System.out.println("You discovered the secret number: " + secret);
            success = true;
            break;
        }

        if (guess < secret) {
            System.out.println("Hint: Your guess is lower than the secret number.");
        } else {
            System.out.println("Hint: Your guess is higher than the secret number.");
        }

        if (round < tries) {
            System.out.println("Remaining attempts: " + (tries - round));
        }

        System.out.println("--------------------------------------------");
    }

    if (!success) {
        System.out.println("\nYou have exhausted all attempts, " + username + ".");
        System.out.println("The secret number was: " + secret);
    }

    System.out.println("\n========== GAME OVER ==========");
    System.out.println("Thank you for playing Number Quest Adventure.");
    input.close();
}


}
