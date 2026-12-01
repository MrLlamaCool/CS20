
/*

Program: GameOf21.java          Last Date of this Revision: 11/23/2026

Purpose: Mastery Exercise 6, Game of 21

Author: Evan Chaba, 
School: CHHS
Course: Computer Programming 20
 

*/

package Mastery;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class GameOf21 {
    private Scanner scanner;

    public GameOf21() {
        scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("=== Welcome to the Game of 21 ===");
        boolean keepPlaying = true;

        while (keepPlaying) {
            playRound();

            System.out.print("\nType 'stop' to quit, or press Enter to play another round: ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("stop")) {
                keepPlaying = false;
            }
            System.out.println("----------------------------------------");
        }

        System.out.println("Thanks for playing!");
        scanner.close();
    }

    private void playRound() {
        Hand playerHand = new Hand("Player");
        Hand computerHand = new Hand("Computer");

        // Deal initial two cards to both
        playerHand.addCard(new Card());
        playerHand.addCard(new Card());
        computerHand.addCard(new Card());
        computerHand.addCard(new Card());

        // Show player's hand
        playerHand.showHand();

        // Player's optional third card
        System.out.print("Would you like a third card? (yes/no): ");
        String choice = scanner.nextLine().trim();
        if (choice.equalsIgnoreCase("yes") || choice.equalsIgnoreCase("y")) {
            Card thirdCard = new Card();
            System.out.println("You drew: " + thirdCard);
            playerHand.addCard(thirdCard);
        }

        // Computer's turn (draws a third card if score is under 16)
        if (computerHand.getTotalPoints() < 16) {
            computerHand.addCard(new Card());
        }

        // Reveal final hands and announce the winner
        System.out.println("\n--- Final Results ---");
        playerHand.showHand();
        computerHand.showHand();
        determineWinner(playerHand, computerHand);
    }

    private void determineWinner(Hand player, Hand computer) {
        int playerScore = player.getTotalPoints();
        int computerScore = computer.getTotalPoints();

        if (player.isBusted() && computer.isBusted()) {
            System.out.println("Result: Both busted! It's a draw.");
        } else if (player.isBusted()) {
            System.out.println("Result: You went over 21! Computer wins.");
        } else if (computer.isBusted()) {
            System.out.println("Result: Computer went over 21! You win!");
        } else if (playerScore > computerScore) {
            System.out.println("Result: You are closer to 21! You win!");
        } else if (computerScore > playerScore) {
            System.out.println("Result: Computer is closer to 21! Computer wins.");
        } else {
            System.out.println("Result: It's a tie!");
        }
    }

    public static void main(String[] args) {
        GameOf21 game = new GameOf21();
        game.start();
    }
}

class Card {
    private int faceValue; // 1 to 13
    private static final Random random = new Random();

    public Card() {
        // Generates a random number between 1 and 13
        this.faceValue = random.nextInt(13) + 1;
    }

    public int getPoints() {
        if (faceValue >= 11 && faceValue <= 13) {
            return 10; // Jack, Queen, King are worth 10
        }
        return faceValue; // Ace is 1, 2-10 are face value
    }

    public String getName() {
        switch (faceValue) {
            case 1:  return "Ace";
            case 11: return "Jack";
            case 12: return "Queen";
            case 13: return "King";
            default: return String.valueOf(faceValue);
        }
    }

    @Override
    public String toString() {
        return getName() + " (" + getPoints() + " pts)";
    }
}

class Hand {
    private List<Card> cards;
    private String ownerName;

    public Hand(String ownerName) {
        this.ownerName = ownerName;
        this.cards = new ArrayList<>();
    }

    public void addCard(Card card) {
        cards.add(card);
    }

    public int getTotalPoints() {
        int total = 0;
        for (Card card : cards) {
            total += card.getPoints();
        }
        return total;
    }

    public boolean isBusted() {
        return getTotalPoints() > 21;
    }

    public void showHand() {
        System.out.print(ownerName + "'s Hand: ");
        for (int i = 0; i < cards.size(); i++) {
            System.out.print(cards.get(i));
            if (i < cards.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" -> Total: " + getTotalPoints());
    }
}

/*  Screen Dump

=== Welcome to the Game of 21 ===
Player's Hand: 10 (10 pts), Ace (1 pts) -> Total: 11
Would you like a third card? (yes/no): yes
You drew: 6 (6 pts)

--- Final Results ---
Player's Hand: 10 (10 pts), Ace (1 pts), 6 (6 pts) -> Total: 17
Computer's Hand: Jack (10 pts), 2 (2 pts), 3 (3 pts) -> Total: 15
Result: You are closer to 21! You win!

Type 'stop' to quit, or press Enter to play another round: 

*/