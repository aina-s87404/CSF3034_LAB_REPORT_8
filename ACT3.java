/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab.pkg8;

/**
 *
 * @author User
 */
public class ACT3 {
   
    public static void main(String[] args) {
        // Declare and create a 50-element array of type double
        double[] alpha = new double[50];

        // Step 1: Initialize the first 25 elements (indices 0 to 24) to index squared
        for (int i = 0; i < 25; i++) {
            alpha[i] = i * i;
        }

        // Step 2: Initialize the last 25 elements (indices 25 to 49) to 3 times index
        for (int i = 25; i < 50; i++) {
            alpha[i] = 3 * i;
        }

        // Step 3: Output the array with 10 elements per line
        for (int i = 0; i < alpha.length; i++) {
            System.out.print(alpha[i] + " ");
            if ((i + 1) % 10 == 0) {
                System.out.println();
            }
        }
    }
}

    

