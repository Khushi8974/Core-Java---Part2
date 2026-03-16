package com.tcs.UserInput;
import java.util.Scanner;
public class Product {
	    int id;
	    String name;
	    double price;

	    // Default Constructor
	    Product() {
	        id = 0;
	        name = "No Product";
	        price = 0;
	    }

	    // Parameterized Constructor
	    Product(int id, String name, double price) {
	        id = id;
	        name = name;
	        price = price;
	    }

	    void display() {
	        System.out.println("Product ID: " + id);
	        System.out.println("Product Name: " + name);
	        System.out.println("Product Price: " + price);
	    }
	
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        Product p1 = new Product();
	        System.out.println("Default Product:");
	        p1.display();

	        System.out.println("\nEnter Product Details");

	        System.out.print("Enter ID: ");
	        int id = sc.nextInt();
	        sc.nextLine();

	        System.out.print("Enter Name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter Price: ");
	        double price = sc.nextDouble();

	        Product p2 = new Product(id, name, price);

	        System.out.println("\nParameterized Product:");
	        p2.display();
	    }
	}

