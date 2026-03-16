package com.tcs.Amazon.signup;

import java.util.Scanner;
public class Userinput {

	public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter a number");
       int num1 = sc.nextInt();
       System.out.println("Enter a another number");
       int num2 = sc.nextInt();
       int num3 = num1+num2;
       System.out.println(num3);
	}
}
