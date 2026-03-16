package com.tcs.UserInput;
import java.util.Scanner;
public class User {
	    int userId;
	    String username;

	    User() {
	        userId = 0;
	        username = "Guest";
	    }

	    User(int userId, String username) {
	        this.userId = userId;
	        this.username = username;
	    }

	    void display() {
	        System.out.println("User ID: " + userId);
	        System.out.println("Username: " + username);
	    }

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        User u1 = new User();
	        System.out.println("Default User:");
	        u1.display();

	        System.out.print("\nEnter User ID: ");
	        int id = sc.nextInt();
	        sc.nextLine();

	        System.out.print("Enter Username: ");
	        String name = sc.nextLine();

	        User u2 = new User(id, name);

	        System.out.println("\nParameterized User:");
	        u2.display();
	    }
	}

