
/*

Program: Reverse.java          Last Date of this Revision: 12/9/2026

Purpose: Create a Reverse application that stores the number corresponding to the elements index in an integer array of 10 elements. For example, the second element, which has index 1, should store 1. The application should then display the title "Countdown" and then list numbers stored in the array in reverse order.

Author: Evan Chaba, 
School: CHHS
Course: Computer Programming 20
 

*/


package SkillBuilders;

public class Reverse {
    public static void main(String[] args) {
        // Create an integer array of 10 elements
        int[] numbers = new int[10];

        // Store the number corresponding to each element's index
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = i;
        }

        // Display the title and list the numbers in reverse order
        System.out.println("Countdown");
        for (int i = numbers.length - 1; i >= 0; i--) {
            System.out.println(numbers[i]);
        }
    }
}



/*  Screen Dump

Countdown
9
8
7
6
5
4
3
2
1
0


*/