package com.tcs.operators;
import java.util.Scanner;
public class Operator {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        
	        System.out.print("Enter your Name: ");
	        String name = sc.nextLine();
	        
	        System.out.print("Enter First Number: ");
	        int a = sc.nextInt();

	        System.out.print("Enter Second Number: ");
	        int b = sc.nextInt();

	        System.out.print("Enter your Age: ");
	        int age = sc.nextInt();

	        // Arithmetic Operators
	        System.out.println("\n--- Arithmetic Operators ---");
	        System.out.println("Addition: " + (a + b));
	        System.out.println("Subtraction: " + (a - b));
	        System.out.println("Multiplication: " + (a * b));
	        System.out.println("Division: " + (a / b));
	        System.out.println("Modulus: " + (a % b));

	        // Relational Operators
	        System.out.println("\n--- Relational Operators ---");
	        System.out.println("a > b : " + (a > b));
	        System.out.println("a < b : " + (a < b));
	        System.out.println("a == b : " + (a == b));
	        System.out.println("a != b : " + (a != b));

	        // Logical Operators
	        System.out.println("\n--- Logical Operators ---");
	        System.out.println("(a>10 && b>10) : " + (a > 10 && b > 10));
	        System.out.println("(a>10 || b>10) : " + (a > 10 || b > 10));
	        System.out.println("!(a>b) : " + !(a > b));

	        // Conditional Operator
	        String result = (age >= 18) ? "Eligible to Vote" : "Not Eligible to Vote";

	        System.out.println("\n--- Conditional Operator ---");
	        System.out.println("Voting Status: " + result);

	        // Assignment Operator
	        a += 5;
	        System.out.println("\n--- Assignment Operator ---");
	        System.out.println("Value of a after a+=5 : " + a);

	        System.out.println("\nThank you " + name);

	    }
	}

