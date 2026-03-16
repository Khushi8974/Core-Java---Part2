package com.tcs.methods;
import java.util.Scanner;
public class CharacterCheck {
	    // Non-static method
	    void convertCase(char ch) {

	        if (Character.isUpperCase(ch)) {
	            char lower = Character.toLowerCase(ch);
	            System.out.println("Lowercase: " + lower);
	        }
	        else if (Character.isLowerCase(ch)) {
	            char upper = Character.toUpperCase(ch);
	            System.out.println("Uppercase: " + upper);
	        }
	        else {
	            System.out.println("Not an alphabet character");
	        }
	    }

	    // Static method calling non-static method
	    public static void checkCharacter() {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a character: ");
	        char ch = sc.next().charAt(0);

	        CharacterCheck obj = new CharacterCheck(); // object created
	        obj.convertCase(ch); // calling non-static method
	    }

	    public static void main(String[] args) {

	        // Static method call
	        checkCharacter();
	    }
	}

