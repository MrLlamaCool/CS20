
/*

Program: EvensAndOdds.java          Last Date of this Revision: 12/14/2026

Purpose: Create an EvensAndOdds java application that generates 25 random integers between 0 and 99 and then displays all the evens on one line and all the odds on the next line.

Author: Evan Chaba, 
School: CHHS
Course: Computer Programming 20
 

*/

package Mastery;
import java.util.Random;

public class EvensAndOdds {
    public static void main(String[] args) {
        int[] numbers = new int[25];
        Random rand = new Random();

        // Generate 25 random integers between 0 and 99
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = rand.nextInt(100);
        }

        // Display all even numbers on one line
        System.out.println("ODD:");
        for (int num : numbers) {
            if (num % 2 != 0) {
                System.out.print(num + " ");
            }
        }
        System.out.println(); // Move to the next line

        // Display all odd numbers on the next line
        System.out.println("EVEN:");
        for (int num : numbers) {
            if (num % 2 == 0) {
                System.out.print(num + " ");
            }
        }
        System.out.println();
    }
}


/*  Screen Dump

ODD:
65 17 63 67 23 43 61 39 97 91 19 87 71 31 17 
EVEN:
68 70 86 18 32 28 18 48 78 68 

*/