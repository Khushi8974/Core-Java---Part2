package com.tcs.UserInput;

import java.util.Scanner;

public class Details {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your Name: ");
        String name = sc.nextLine();

        System.out.print("Enter your Age: ");
        int age = sc.nextInt();

        System.out.print("Enter your Gender (M/F): ");
        char gender = sc.next().charAt(0);

        System.out.print("Enter your Phone Number: ");
        long phone = sc.nextLong();

        System.out.print("Enter your Height: ");
        float height = sc.nextFloat();

        System.out.print("Enter your Weight: ");
        double weight = sc.nextDouble();

        System.out.print("Are you a Student? (true/false): ");
        boolean isStudent = sc.nextBoolean();

        System.out.print("Enter your Percentage: ");
        double percentage = sc.nextDouble();

        System.out.print("Enter your Blood Group: ");
        String bloodGroup = sc.next();

        System.out.print("Enter your City: ");
        String city = sc.nextLine();

        System.out.print("Enter your State: ");
        String state = sc.nextLine();

        System.out.print("Enter your Country: ");
        String country = sc.nextLine();

        System.out.print("Enter your PIN Code: ");
        int pincode = sc.nextInt();

        System.out.print("Enter number of Family Members: ");
        byte familyMembers = sc.nextByte();

        System.out.print("Enter your Salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter your Email: ");
        String email = sc.nextLine();

        System.out.print("Enter your Profession: ");
        String profession = sc.nextLine();

    }
}
