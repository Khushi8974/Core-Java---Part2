package com.tcs.UserInput;
import java.util.Scanner;
public class Employee1 {
	    int empId;
	    String empName;
	    double salary;

	    // Default Constructor
	    Employee1() {
	        empId = 0;
	        empName = "No Name";
	        salary = 0;
	        System.out.println("Default Constructor Called");
	    }

	    // Parameterized Constructor
	    Employee1(int empId, String empName, double salary) {
	        this.empId = empId;
	        this.empName = empName;
	        this.salary = salary;
	        System.out.println("Parameterized Constructor Called");
	    }

	    void display() {
	        System.out.println("Employee ID: " + empId);
	        System.out.println("Employee Name: " + empName);
	        System.out.println("Salary: " + salary);
	    }

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        // Default Constructor Object
	        Employee1 e1 = new Employee1();
	        System.out.println("\nDefault Employee Data:");
	        e1.display();

	        // User Input
	        System.out.println("\nEnter Employee Details");

	        System.out.print("Enter ID: ");
	        int id = sc.nextInt();
	        sc.nextLine();

	        System.out.print("Enter Name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter Salary: ");
	        double salary = sc.nextDouble();

	        // Parameterized Constructor Object
	        Employee1 e2 = new Employee1(id, name, salary);

	        System.out.println("\nParameterized Employee Data:");
	        e2.display();
	    }
	}