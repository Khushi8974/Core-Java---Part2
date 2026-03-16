package com.tcs.UserInput;
import java.util.Scanner;
public class Student {

	    int id;
	    String name;
	    int age;

	    // Default Constructor
	    Student() {
	        id = 0;
	        name = "Not Given";
	        age = 0;
	        System.out.println("Default Constructor Called");
	    }

	    // Parameterized Constructor
	    Student(int id, String name, int age) {
	        id = id;
	        name = name;
	        age = age;
	        System.out.println("Parameterized Constructor Called");
	    }

	    // Method to display student data
	    void display() {
	        System.out.println("Student ID: " + id);
	        System.out.println("Student Name: " + name);
	        System.out.println("Student Age: " + age);
	    }


	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        // Default Constructor Object
	        Student s1 = new Student();
	        System.out.println("\nDefault Constructor Student Data:");
	        s1.display();

	        // User Input for Parameterized Constructor
	        System.out.println("\nEnter Student Details:");

	        System.out.print("Enter ID: ");
	        int id = sc.nextInt();
	        sc.nextLine();

	        System.out.print("Enter Name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter Age: ");
	        int age = sc.nextInt();

	        // Parameterized Constructor Object
	        Student s2 = new Student(id, name, age);

	        System.out.println("\nParameterized Constructor Student Data:");
	        s2.display();

	    }
	}

