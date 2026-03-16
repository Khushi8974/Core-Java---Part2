package com.tcs.UserInput;
import java.util.Scanner;
public class CharacterCheck {
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a character: ");
	        char ch = sc.next().charAt(0);
	        
	        if (ch >= 'A' && ch <= 'Z') {
	            char lower = (char) (ch + 32);
	            System.out.println("Lowercase: " + lower);
	        }

	      
	        else if (ch >= 'a' && ch <= 'z') {
	            char upper = (char) (ch - 32);
	            System.out.println("Uppercase: " + upper);
	        }

	        else if (ch >= '0' && ch <= '9') {
	            int num = ch - '0';

	            if (num % 2 == 0) {
	                System.out.println("Digit is Even");
	            } else {
	                System.out.println("Digit is Odd");
	            }
	        }

	        else {
	            int ascii = (int) ch;
	            System.out.println("Special Character ASCII Value: " + ascii);
	        }
	    }
	}  