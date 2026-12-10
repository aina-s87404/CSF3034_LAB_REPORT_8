/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab.pkg8;

/**
 *
 * @author User
 */
import java.util.Scanner;
public class ACT2 {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);

        // Step 1: Prompt for the number of students and create the array
        System.out.print("Enter the total number of students: ");
        int numStudents = input.nextInt();
        double[] scores = new double[numStudents];

        // Step 2: Read all student scores
        System.out.print("Enter " + numStudents + " scores: ");
        for (int i = 0; i < scores.length; i++) {
            scores[i] = input.nextDouble();
        }

        // Step 3: Find the best (maximum) score
        double bestScore = scores[0];
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > bestScore) {
                bestScore = scores[i];
            }
        }

        // Step 4: Determine and display grades based on the best score
        for (int i = 0; i < scores.length; i++) {
            char grade;
            if (scores[i] >= bestScore - 10) {
                grade = 'A';
            } else if (scores[i] >= bestScore - 20) {
                grade = 'B';
            } else if (scores[i] >= bestScore - 30) {
                grade = 'C';
            } else if (scores[i] >= bestScore - 40) {
                grade = 'D';
            } else {
                grade = 'F';
            }

            System.out.println("Student " + i + " score is " + scores[i] + " and grade is " + grade);
        }

        input.close();
    }
}
        
    
    

