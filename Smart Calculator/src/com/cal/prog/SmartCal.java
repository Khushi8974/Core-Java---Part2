package com.cal.prog;

import java.util.Scanner;


import com.addition.prog.Addition;
import com.subtraction.prog.Subtraction;
import com.multiplication.prog.Product;
import com.division.prog.Division;
import com.extra.prog.Extra;

public class SmartCal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;
        while(true)
        {
            System.out.println("\nWELCOME TO SMART CALCULATOR");
            System.out.print("Choose option: ");
            System.out.println("\nEnter 1 for Addition");
            System.out.println("Enter 2 for Subtraction");
            System.out.println("Enter 3 for Multiplication");
            System.out.println("Enter 4 for Division");
            System.out.println("Enter 5 for Extra Operations");
            System.out.println("Enter 6 for Exit");
      
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n--- ADDITION ---");
                    System.out.println("Enter 1 for Add 2 Numbers");
                    System.out.println("Enter 2 for Add 3 Numbers");
                    int addChoice = sc.nextInt();

                    if (addChoice == 1) {
                        System.out.print("Enter two numbers: ");
                        int a = sc.nextInt();
                        int b = sc.nextInt();
                        System.out.println("Result: " + Addition.add(a, b));
                    } else {
                        System.out.print("Enter three numbers: ");
                        int a = sc.nextInt();
                        int b = sc.nextInt();
                        int c = sc.nextInt();
                        Addition obj = new Addition();
                        System.out.println("Result: " + obj.addThree(a, b, c));
                    }
                    break;

                case 2:
                    System.out.println("\n--- SUBTRACTION ---");
                    System.out.println("Enter 1 for Subtract 2 Numbers");
                    System.out.println("Enter 2 for Subtract 3 Numbers");
                    int subChoice = sc.nextInt();

                    if (subChoice == 1) {
                        System.out.print("Enter two numbers: ");
                        int a = sc.nextInt();
                        int b = sc.nextInt();
                        System.out.println("Result: " + Subtraction.subtract(a, b));
                    } else {
                        System.out.print("Enter three numbers: ");
                        int a = sc.nextInt();
                        int b = sc.nextInt();
                        int c = sc.nextInt();
                        Subtraction obj = new Subtraction();
                        System.out.println("Result: " + obj.subtractThree(a, b, c));
                    }
                    break;

                case 3:
                    System.out.println("\n--- MULTIPLICATION ---");
                    System.out.println("Enter 1 for Multiply 2 Numbers");
                    System.out.println("Enter 2 for Multiply 3 Numbers");
                    int mulChoice = sc.nextInt();

                    if (mulChoice == 1) {
                        System.out.print("Enter two numbers: ");
                        int a = sc.nextInt();
                        int b = sc.nextInt();
                        System.out.println("Result: " + Product.multiply(a, b));
                    } else {
                        System.out.print("Enter three numbers: ");
                        int a = sc.nextInt();
                        int b = sc.nextInt();
                        int c = sc.nextInt();
                        Product obj = new Product();
                        System.out.println("Result: " + obj.multiplyThree(a, b, c));
                    }
                    break;

                case 4:
                    System.out.println("\n--- DIVISION ---");
                    System.out.println("Enter 1 for Divide 2 Numbers");
                    System.out.println("Enter 2 for Divide 3 Numbers");
                    int divChoice = sc.nextInt();

                    if (divChoice == 1) {
                        System.out.print("Enter two numbers: ");
                        int a = sc.nextInt();
                        int b = sc.nextInt();
                        System.out.println("Result: " + Division.divide(a, b));
                    } else {
                        System.out.print("Enter three numbers: ");
                        int a = sc.nextInt();
                        int b = sc.nextInt();
                        int c = sc.nextInt();
                        Division obj = new Division();
                        System.out.println("Result: " + obj.divideThree(a, b, c));
                    }
                    break;

                case 5:
                    System.out.println("\n--- EXTRA OPERATIONS ---");
                    System.out.println("Enter 1 for Convert Lower to Upper");
                    System.out.println("Enter 2 for Convert Upper to Lower");
                    System.out.println("Enter 3 for Square");
                    System.out.println("Enter 4 for Cube");
                    int extraChoice = sc.nextInt();
                    sc.nextLine(); 

                    switch (extraChoice) {

                        case 1:
                            System.out.print("Enter text: ");
                            String text1 = sc.nextLine();
                            System.out.println("Result: " + Extra.convertLowerIntoUpper(text1));
                            break;

                        case 2:
                            System.out.print("Enter text: ");
                            String text2 = sc.nextLine();
                            Extra e1 = new Extra();
                            System.out.println("Result: " + e1.convertUpperIntoLower(text2));
                            break;

                        case 3:
                            System.out.print("Enter number: ");
                            int num1 = sc.nextInt();
                            System.out.println("Square: " + Extra.sqr(num1));
                            break;

                        case 4:
                            System.out.print("Enter number: ");
                            int num2 = sc.nextInt();
                            Extra e2 = new Extra();
                            System.out.println("Cube: " + e2.cube(num2));
                            break;

                        default:
                            System.out.println("Invalid Extra Option!");
                    }
                    break;

                case 6:
                    System.out.println("Thank You for Using Smart Calculator!");
                    break;

                default:
                    System.out.println("Invalid Choice! Try Again.");
            }

        }
    }
}