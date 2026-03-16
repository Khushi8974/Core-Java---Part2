package com.tcs.methods;
import java.util.Scanner;
public class Number {


	    // Static Non-Parameterized Method
	    static void show() {
	        System.out.println("Static Non-Parameterized Method");
	    }

	    // Static Parameterized Method
	    static void show(int a) {
	        System.out.println("Static Parameterized Method: " + a);
	    }

	    // Non-Static Non-Parameterized Method
	    void display() {
	        System.out.println("Non-Static Non-Parameterized Method");
	    }

	    // Non-Static Parameterized Method (Overloaded)
	    void display(int a, int b) {
	        System.out.println("Sum = " + (a + b));
	    }

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        // Calling static methods
	        show();

	        System.out.print("Enter one number: ");
	        int x = sc.nextInt();
	        show(x);

	        // Object for non-static methods
	        Number obj = new Number();

	        obj.display();

	        System.out.print("Enter two numbers: ");
	        int a = sc.nextInt();
	        int b = sc.nextInt();

	        obj.display(a, b);
	    }
	}