/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.icetask3;
import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class IceTask3 {

     public static void main(String[] args) {
        
        // Create a Scanner object to read input from the keyboard
        Scanner input = new Scanner(System.in);
        
        // Prompt the user to enter a string
        System.out.print("Enter a string: ");
        
        // Store the user's input as a String
        String text = input.nextLine();
        
        // Display a heading for clarity in the output
        System.out.println("\nCharacter and ASCII Values:");
        
        // Use a for loop to iterate through each character in the string
        // text.length() gives the total number of characters in the string
        for (int i = 0; i < text.length(); i++) {
            
            // Extract the character at the current index (position)
            char currentChar = text.charAt(i);
            
            // Convert the character to its ASCII value
            // This is done by casting the char data type to an int
            int asciiValue = (int) currentChar;
            
            // Display the character and its ASCII value in a readable format
            System.out.println("Character: '" + currentChar + "' -> ASCII: " + asciiValue);
        }
        
        // Close the Scanner object to free system resources
        input.close();
    }

}
