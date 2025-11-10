/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package Login;

import java.util.Scanner;

/**
 *
 * @author mpilo
 */
public class Login {
/*public static boolean checkPasswordComplexity() {
  String password=input.nextLine();
            boolean capitalLetter=false;
            boolean smallLetter=false;
            boolean digit=false;
            boolean specialChar=false;
            if (password.length()<8) {
        System.out.println("Your password is less than 8 characters"); 
        // now going to repeat the method if the user insert an invalid password
               checkPasswordComplexity(); }
      
            for (int p=0;p<password.length();p++) {
            if(password.charAt(p)>=65 && password.charAt(p)<=90) {
               capitalLetter=true;}
            else if(password.charAt(p)>=97 && password.charAt(p)<=122) {
               smallLetter=true;}
            else if(password.charAt(p)>=48 && password.charAt(p)<=57) {
               digit=true;}
            else if(password.charAt(p)>=33 && password.charAt(p)<=47 || password.charAt(p)>=58 && password.charAt(p)<=64 || password.charAt(p)>=91 && password.charAt(p)<=96 || password.charAt(p)>=123 && password.charAt(p)<=126) {
               specialChar=true;} }
  
}*/
    
    
    
    
    
    
    
    
    
    
    
    
     public static String userName;
    public static boolean checkUserName() {
      int LIMIT=5;
      boolean underscore= false;
      boolean userNameLength=false;    
      for (int u=0;u<userName.length() ; u++) {
           if (userName.charAt(u)==95) {
                  underscore=true;                } }
           if (userName.length()<=LIMIT) {
                  userNameLength=true;     }
        return true; }
   
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
        System.out.println("Hello :) My name is Blue and I am here to help you manage your Tasks.\nFirstly, please enter your name bellow...");
        String userFullName=input.nextLine();
        System.out.println("Great!Nice to know you " +userFullName+ "\n Please enter your last name bellow...");
        String userLastName=input.nextLine();
        System.out.println("Wonderful, now we are going to set up your login details\nPlease enter your username bellow...\nCaution, username must consist of 5 letters and an underscore.");
        
        userName = input.nextLine(); 
        checkUserName();
    }
}
