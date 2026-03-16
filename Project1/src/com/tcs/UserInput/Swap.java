package com.tcs.UserInput;

import java.util.Scanner;

public class Swap {
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter first number: ");
	        int num1 = sc.nextInt();

	        System.out.print("Enter second number: ");
	        int num2 = sc.nextInt();

	        System.out.println("Before Swapping:");
	        System.out.println("First Number = " + num1);
	        System.out.println("Second Number = " + num2);

	        // Swapping using third variable
	        int x = num1;
	        num1 = num2;
	        num2 = x;

	        System.out.println("After Swapping:");
	        System.out.println("First Number = " + num1);
	        System.out.println("Second Number = " + num2);
	    }
	}

