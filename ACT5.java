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
public class ACT5 {
    public static void main (String[]args){    
        Scanner input = new Scanner(System.in);
        
        //1.Declare variables in 2D array
        double [][] temperatures = new double[12][2];
        double sumHigh=0;
        double sumLow=0;
        double avgHigh,avgLow;
        double highestTemp,lowestTemp;
        
        
        //2.Input highest and lowest temperatures for each month
        for (int month =0; month <12; month++) {
            System.out.print("Enter highest temperature for month: ");
            temperatures[month][0]= input.nextDouble();
            
            System.out.print("Enter lowest temperature for month " + (month + 1) + ": ");
            temperatures[month][1] = input.nextDouble();
        }

        // 3. Initialize yearly highest and lowest with the first month's values
        highestTemp = temperatures[0][0];
        lowestTemp = temperatures[0][1];

        // 4. Process array to calculate sums and find yearly extremes
        for (int month = 0; month < 12; month++) {
            // Accumulate totals for averages
            sumHigh += temperatures[month][0];
            sumLow += temperatures[month][1];

            // Check for new highest temperature of the year
            if (temperatures[month][0] > highestTemp) {
                highestTemp = temperatures[month][0];
            }

            // Check for new lowest temperature of the year
            if (temperatures[month][1] < lowestTemp) {
                lowestTemp = temperatures[month][1];
            }
        }

        // 5. Calculate averages
        avgHigh = sumHigh / 12.0;
        avgLow = sumLow / 12.0;

        // 6. Display results
        System.out.println("\n--- Yearly Temperature Summary ---");
        System.out.printf("Average high temperature: %.2f%n", avgHigh);
        System.out.printf("Average low temperature: %.2f%n", avgLow);
        System.out.printf("Highest temperature of the year: %.2f%n", highestTemp);
        System.out.printf("Lowest temperature of the year: %.2f%n", lowestTemp);

        input.close();
    }
            
            
        }
        
                
        
    

