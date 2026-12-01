
/*

Program: Nim2.java          Last Date of this Revision: 11/30/2026

Purpose: Mastery Exercise 5, The game of Nim
Author: Evan Chaba, 
School: CHHS
Course: Computer Programming 20
 

*/

package Mastery;
import java.util.Random;
import java.util.Scanner;

public class Nim2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Pile pile = new Pile();
        ComputerPlayer computer = new ComputerPlayer();
        boolean isPlayerTurn = true; // Player goes first

        System.out.println("Welcome to Nim!");
        System.out.println("Take 1, 2, or 3 stones per turn. Whoever takes the last stone loses.\n");

        while (!pile.isEmpty()) {
            System.out.println("Stones remaining: " + pile.getStones());

            if (isPlayerTurn) {
                int playerChoice = getValidPlayerInput(scanner, pile);
                pile.removeStones(playerChoice);

                if (pile.isEmpty()) {
                    System.out.println("\nYou took the last stone. Computer wins!");
                }
            } else {
                int compChoice = computer.takeTurn(pile.getStones());
                pile.removeStones(compChoice);
                System.out.println("Computer takes " + compChoice + " stone(s).\n");

                if (pile.isEmpty()) {
                    System.out.println("The computer took the last stone. You win!");
                }
            }

            // Switch turns
            isPlayerTurn = !isPlayerTurn;
        }

        scanner.close();
    }

    private static int getValidPlayerInput(Scanner scanner, Pile pile) {
        int choice = 0;
        while (true) {
            System.out.print("How many stones would you like to take (1-3)? ");
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                if (pile.isValidMove(choice)) {
                    break;
                } else {
                    System.out.println("Invalid move. You must take between 1 and "
                            + Math.min(3, pile.getStones()) + " stone(s).");
                }
            } else {
                System.out.println("Please enter a valid number.");
                scanner.next(); // Clear invalid input
            }
        }
        return choice;
    }
}

class Pile {
    private int stones;

    public Pile() {
        Random rand = new Random();
        // Generates a random integer between 15 and 30 (inclusive)
        this.stones = rand.nextInt(16) + 15;
    }

    public int getStones() {
        return stones;
    }

    public boolean isValidMove(int amount) {
        return amount >= 1 && amount <= 3 && amount <= stones;
    }

    public void removeStones(int amount) {
        if (isValidMove(amount)) {
            stones -= amount;
        }
    }

    public boolean isEmpty() {
        return stones <= 0;
    }
}

class ComputerPlayer {
    private Random rand;

    public ComputerPlayer() {
        this.rand = new Random();
    }

    public int takeTurn(int remainingStones) {
        // The computer can take at most 3 stones, or whatever is left if < 3
        int maxAllowed = Math.min(3, remainingStones);
        return rand.nextInt(maxAllowed) + 1;
    }
}

/*  Screen Dump

Welcome to Nim!
Take 1, 2, or 3 stones per turn. Whoever takes the last stone loses.

Stones remaining: 25
How many stones would you like to take (1-3)? 3
Stones remaining: 22
Computer takes 1 stone(s).

Stones remaining: 21
How many stones would you like to take (1-3)? 3
Stones remaining: 18
Computer takes 2 stone(s).

Stones remaining: 16
How many stones would you like to take (1-3)? 3
Stones remaining: 13
Computer takes 3 stone(s).

Stones remaining: 10
How many stones would you like to take (1-3)? 3
Stones remaining: 7
Computer takes 2 stone(s).

Stones remaining: 5
How many stones would you like to take (1-3)? 1
Stones remaining: 4
Computer takes 2 stone(s).

Stones remaining: 2
How many stones would you like to take (1-3)? 1
Stones remaining: 1
Computer takes 1 stone(s).

The computer took the last stone. You win!


*/