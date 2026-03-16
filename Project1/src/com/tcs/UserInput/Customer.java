package com.tcs.UserInput;
import java.util.Scanner;
public class Customer {
	
	    int customerId;
	    String customerName;
	    String city;

	    Customer() {
	        customerId = 0;
	        customerName = "Unknown";
	        city = "Not Given";
	    }

	    Customer(int customerId, String customerName, String city) {
	        this.customerId = customerId;
	        this.customerName = customerName;
	        this.city = city;
	    }

	    void display() {
	        System.out.println("Customer ID: " + customerId);
	        System.out.println("Customer Name: " + customerName);
	        System.out.println("City: " + city);
	    }

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        Customer c1 = new Customer();
	        System.out.println("Default Customer:");
	        c1.display();

	        System.out.print("\nEnter Customer ID: ");
	        int id = sc.nextInt();
	        sc.nextLine();

	        System.out.print("Enter Customer Name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter City: ");
	        String city = sc.nextLine();

	        Customer c2 = new Customer(id, name, city);

	        System.out.println("\nParameterized Customer:");
	        c2.display();
	    }
	}

