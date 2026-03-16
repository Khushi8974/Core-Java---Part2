package com.tcs.UserInput;
import java.util.Scanner;
public class PrintName {
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter your name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter your age: ");
	        int age = sc.nextInt();
	        for (int i = 1; i <= age; i++) 
	        {
	            System.out.println(i + ". " + name);
	        }
	    }
	}