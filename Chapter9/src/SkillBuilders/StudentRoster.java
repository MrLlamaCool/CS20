
/*

Program: StudentRoster.java          Last Date of this Revision: 12/11/2026

Purpose: Create a StudentRoster application that prompts the user for the number of students in the class and then prompts the user for each student's name that stores the name in an array. After all the names have been entered, the application should display the title "Student Roster" and then list the names in the array.

Author: Evan Chaba, 
School: CHHS
Course: Computer Programming 20
 

*/


package SkillBuilders;
import java.util.Scanner;

public class StudentRoster {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt for the number of students
        System.out.print("Enter the number of students in the class: ");
        int numStudents = scanner.nextInt();
        scanner.nextLine(); // Consume the leftover newline character

        // Create an array to hold the student names
        String[] roster = new String[numStudents];

        // Loop to collect each student's name
        for (int i = 0; i < numStudents; i++) {
            System.out.print("Enter student " + (i + 1) + "'s name: ");
            roster[i] = scanner.nextLine();
        }

        // Display the roster title and list the names
        System.out.println("\nStudent Roster");
        for (String student : roster) {
            System.out.println(student);
        }

        scanner.close();
    }
}


/*  Screen Dump

Enter the number of students in the class: 5
Enter student 1's name: Evam
Enter student 2's name: Abdalla 
Enter student 3's name: Rupert
Enter student 4's name: Bob
Enter student 5's name: Theodore

Student Roster
Evam
Abdalla 
Rupert
Bob
Theodore


*/