package com.tcs.UserInput;

import java.util.Scanner;

public class Employee {
	 public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter your Name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter your Age: ");
	        short age = sc.nextShort();
	      
	        System.out.print("Enter your Blood Group: ");
	        String bloodGroup = sc.next();
	        
	        System.out.print("Enter your Gender (M/F): ");
	        char gender = sc.next().charAt(0);

	        System.out.print("Enter your City: ");
	        String city = sc.next();

	        System.out.print("Enter your Phone Number: ");
	        long phone = sc.nextLong();

	        System.out.print("Enter your State: ");
	        String state = sc.next();
	        
	        System.out.print("Enter your Height: ");
	        float height = sc.nextFloat();

	        System.out.print("Enter your Weight: ");
	        double weight = sc.nextDouble();
	        
	        System.out.print("Are you a Permanent Employee? (true/false): ");
	        boolean isPermanent = sc.nextBoolean();
	        
	        System.out.print("Enter your Salary: ");
	        double salary = sc.nextDouble();
	        
	        System.out.print("Enter your Bonus: ");
	        double bonus = sc.nextDouble();
	       
	        
	        System.out.print("Enter your PIN Code: ");
	        int pincode = sc.nextInt();

	        System.out.print("Enter your Country: ");
	        String country = sc.next();

	        System.out.print("Enter number of Family Members: ");
	        byte familyMembers = sc.nextByte();
	        
	        System.out.print("Enter your Profession: ");
	        sc.nextLine(); 
	        String profession = sc.nextLine();

	     
	        System.out.println("\n===== EMPLOYEE DETAILS =====");
	        System.out.println("Name: " + name);
	        System.out.println("Age: " + age);
	        System.out.println("Blood Group: " + bloodGroup);
	        System.out.println("Gender: " + gender);
	        System.out.println("City: " + city);
	        System.out.println("Phone: " + phone);
	        System.out.println("State: " + state);
	        System.out.println("Height: " + height);
	        System.out.println("Weight: " + weight);
	        System.out.println("Permanent Employee: " + isPermanent);
	        System.out.println("Salary: " + salary);
	        System.out.println("Bonus Percentage: " + bonus);
	        System.out.println("PIN Code: " + pincode);
	        System.out.println("Country: " + country);
	        System.out.println("Family Members: " + familyMembers);
	        System.out.println("Profession: " + profession);
	        
	    }
	}


