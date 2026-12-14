
/*

Program: Squares.java          Last Date of this Revision: 12/9/2026

Purpose: Create a squares application that stores the square of an element's index in an integer array of 5 elements. For example, the third element, which has index 2, should store 4. The application should then display the value of each element in the array.

Author: Evan Chaba, 
School: CHHS
Course: Computer Programming 20
 

*/


package SkillBuilders;

public class Squares {
    public static void main(String[] args) {
        // Create an integer array of 5 elements
        int[] squares = new int[5];

        // Store the square of each element's index
        for (int i = 0; i < squares.length; i++) {
            squares[i] = i * i;
        }

        // Display the value of each element in the array
        for (int i = 0; i < squares.length; i++) {
            System.out.println("Number at index " + i + ": " + squares[i]);
        }
    }
}

/*  Screen Dump

Number at index 0: 0
Number at index 1: 1
Number at index 2: 4
Number at index 3: 9
Number at index 4: 16


*/