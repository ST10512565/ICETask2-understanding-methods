/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ice_activity2_st10512565;

import java.util.Scanner;

public class ICE_ACTIVITY2_ST10512565 {

    public static void main(String[] args) {
     Scanner inp = new Scanner (System.in);
     
     //Calculate avg 
     double avg = StudentUtility.CalculateAverage(100, 150,160, 200);
             System.out.println("Average: " + avg);
             
   System.out.print("Enter minutes: ");
             int minutes = inp.nextInt();
             double seconds = StudentUtility.ConvertMinutesToSeconds( minutes);
             System.out.println("Seconds: " + seconds);
             
     //GetFullName
     String FullName = StudentUtility.GetFullName("Helder", "Cardoso");
     System.out.println("Full Name: " + FullName );
     
     
     
     
     //IsMultipleOf5
     boolean result1 = StudentUtility.IsMultipleOf5(20);
     boolean result2 = StudentUtility.IsMultipleOf5(9);
     System.out.println("20 is a multiple of 5: " + result1);
     System.out.println("9 is a multiple of 5: " + result2);
     
             
    }
}
