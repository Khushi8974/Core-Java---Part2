package com.tcs.UserInput;

import java.util.Scanner;

public class Character {
    
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a character: ");
	        char ch = sc.next().charAt(0);
         
	        if (ch >= 'A' && ch <= 'Z') 
	        {              
	            System.out.println("Uppercase Character");
	        } 
	        else if (ch >= 'a' && ch <= 'z') 
	        {
	            System.out.println("Lowercase Character");
	        } 
	        else if (ch >= '0' && ch <= '9') 
	        {
	            System.out.println("Digit Character");
	        } 
	        else 
	        {
	            System.out.println("Special Character");
	        }
                     
	    }
	}
