
/*

Program: RandomStats.java          Last Date of this Revision: 12/14/2026

Purpose: Create a RandomStats application that generates 500 random numbers between 0 and 9 and then displays the number of occurrences of each number.

Author: Evan Chaba, 
School: CHHS
Course: Computer Programming 20
 

*/

package Mastery;
import java.util.Random;

public class RandomStats {
    public static void main(String[] args) {
        // Array of size 10 to store counts for numbers 0 through 9
        int[] counts = new int[10];
        Random rand = new Random();

        // Generate 500 random numbers between 0 and 9
        for (int i = 0; i < 500; i++) {
            int num = rand.nextInt(10); // Generates a number from 0 to 9
            counts[num]++;              // Increment the count at that number's index
        }

        // Display the results
        System.out.println("Number\tOccurrences");
        for (int i = 0; i < counts.length; i++) {
            System.out.println(i + "\t" + counts[i]);
        }
    }
}


/*  Screen Dump

Number	Occurrences
0	55
1	47
2	39
3	60
4	57
5	51
6	53
7	40
8	46
9	52


*/