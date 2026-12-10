/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab.pkg8;

/**
 *
 * @author User
 */
import java.util.Scanner;
public class ACT1 {

    /**
     * @param args the command line arguments
     */
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Declare and create an integer array of size 5
        int[] numbers = new int[5];

        // Step 1: Read 5 integer values from the user
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter integer " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        // Step 2: Initialize max with the first element
        int max = numbers[0];

        // Step 3: Find the maximum value in the array
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }

        // Step 4: Display the list of array elements
        System.out.print("\nArray elements: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }

        // Step 5: Display the maximum value
        System.out.println("\nMaximum value: " + max);

        input.close();
    }
}