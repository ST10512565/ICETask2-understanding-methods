/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ice_activity2_st10512565;


public class StudentUtility {
    
    // CalculateAverage
    public static double CalculateAverage(double nr1 , double nr2 , double nr3 , double nr4) {
        double avg = (nr1 + nr2 + nr3 + nr4) / 4;
        return avg;
    }
    
    
    // ConvertMinstoSeconds
    public static double ConvertMinutesToSeconds (int minutes){
        return minutes * 60;
    }
    
    
    //GetFullName
    public  static String GetFullName(String name , String Surname){
        return name + " " + Surname;
    }
     // IsMultipleOf5
    public static boolean IsMultipleOf5 ( int number ){
        if (number % 5==0 ){
            return true;
        }else{
            return false;
        }
    } 
}  
  

 
