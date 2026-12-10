/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab.pkg8;

/**
 *
 * @author User
 */
public class ACT4 {
   
    public static void main(String[] args) {
        // Initialize the 5x5 2D array with Student ID (col 0) and Marks 1-4 (cols 1-4)
        int[][] records = {
            {1, 78, 90, 40, 75},
            {2, 90, 83, 75, 68},
            {3, 40, 80, 53, 69},
            {4, 75, 80, 98, 95},
            {5, 64, 50, 41, 70}
        };

        // Calculate and display total marks for each student
        for (int row = 0; row < records.length; row++) {
            int total = 0;

            // Start col at 1 to skip column 0 (Student ID)
            for (int col = 1; col < records[row].length; col++) {
                total += records[row][col];
            }

            System.out.println("Student ID: " + records[row][0] + " - Total Marks: " + total);
        }
    }
}

