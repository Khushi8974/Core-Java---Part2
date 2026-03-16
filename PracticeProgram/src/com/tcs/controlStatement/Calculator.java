package com.tcs.controlStatement;
import java.util.Scanner;
public class Calculator {
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.println("===== CALCULATOR MENU =====");
	        System.out.println("1. Addition");
	        System.out.println("2. Subtraction");
	        System.out.println("3. Multiplication");
	        System.out.println("4. Division");
	        System.out.println("5. Modulus");
	        System.out.println("6. Square of Number");
	        System.out.println("7. Exit");

	        System.out.print("Enter your choice: ");
	        int choice = sc.nextInt();

	        int a, b;

	        switch (choice) {

	            case 1:
	                System.out.print("Enter two numbers: ");
	                a = sc.nextInt();
	                b = sc.nextInt();
	                System.out.println("Addition = " + (a + b));
	                break;

	            case 2:
	                System.out.print("Enter two numbers: ");
	                a = sc.nextInt();
	                b = sc.nextInt();
	                System.out.println("Subtraction = " + (a - b));
	                break;

	            case 3:
	                System.out.print("Enter two numbers: ");
	                a = sc.nextInt();
	                b = sc.nextInt();
	                System.out.println("Multiplication = " + (a * b));
	                break;

	            case 4:
	                System.out.print("Enter two numbers: ");
	                a = sc.nextInt();
	                b = sc.nextInt();
	                if (b != 0)
	                    System.out.println("Division = " + (a / b));
	                else
	                    System.out.println("Division by zero not allowed");
	                break;

	            case 5:
	                System.out.print("Enter two numbers: ");
	                a = sc.nextInt();
	                b = sc.nextInt();
	                System.out.println("Modulus = " + (a % b));
	                break;

	            case 6:
	                System.out.print("Enter a number: ");
	                a = sc.nextInt();
	                System.out.println("Square = " + (a * a));
	                break;

	            case 7:
	                System.out.println("Program Exited");
	                break;

	            default:
	                System.out.println("Invalid Choice");
	        }
	    }	
}
