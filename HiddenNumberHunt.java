/*
Hidden Number Hunt
A fresh, original, fully unique number guessing game.
Created with different logic, structure, and messages.
*/

import java.util.Scanner;
import java.util.Random;

public class HiddenNumberHunt {

```
public static void main(String[] args) {

    Scanner scan = new Scanner(System.in);
    Random rand = new Random();

    System.out.println("********** HIDDEN NUMBER HUNT **********");
    System.out.print("Enter your name: ");
    String name = scan.nextLine();

    System.out.println("\nHello " + name + ", select your difficulty:");
    System.out.println("1. Rookie      (10 attempts)");
    System.out.println("2. Skilled     (7 attempts)");
    System.out.println("3. Master      (5 attempts)");
    System.out.println("****************************************");

    int option;
    int totalAttempts = 0;

    while (true) {
        System.out.print("Choose level (1-3): ");
        option = scan.nextInt();

        switch (option) {
            case 1 -> totalAttempts = 10;
            case 2 -> totalAttempts = 7;
            case 3 -> totalAttempts = 5;
            default -> {
                System.out.println("Invalid option. Try again.");
                continue;
            }
        }
        break;
    }

    int target = rand.nextInt(100) + 1;
    boolean isFound = false;

    System.out.println("\nA hidden number between 1 and 100 has been generated.");
    System.out.println("You must uncover it within " + totalAttempts + " attempts.");
    System.out.println("****************************************");

    for (int turn = 1; turn <= totalAttempts; turn++) {

        System.out.print("Attempt " + turn + " → Enter your guess: ");
        int userGuess = scan.nextInt();

        if (userGuess == target) {
            System.out.println("\nWell played, " + name + "!");
            System.out.println("You uncovered the hidden number: " + target);
            isFound = true;
            break;
        }

        if (userGuess < target) {
            System.out.println("Your guess is too low.");
        } else {
            System.out.println("Your guess is too high.");
        }

        if (turn < totalAttempts) {
            System.out.println("Attempts left: " + (totalAttempts - turn));
        }

        System.out.println("----------------------------------------");
    }

    if (!isFound) {
        System.out.println("\nYou failed to find the number, " + name + ".");
        System.out.println("The hidden number was: " + target);
    }

    System.out.println("\n********** GAME SESSION ENDED **********");
    System.out.println("Thanks for playing Hidden Number Hunt.");
    scan.close();
}
```

}
