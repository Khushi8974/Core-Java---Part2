package com.tcs.UserInput;

import java.util.Scanner;

public class Qpizza {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("========= Welcome to Qpizza =========");

        char continueOrder = 'y';   // Initialized properly

        do {

            int totalBill = 0;

            System.out.println("\nChoose City:");
            System.out.println("Enter 1 for Gurugram location");
            System.out.println("Enter 2 for Noida location");
            System.out.println("Enter 3 for Delhi location");
            System.out.println("Enter 4 for Chandigarh location");

            int city = sc.nextInt();
            String location = "";

            switch (city) {
                case 1:
                    location = "Gurugram";
                    break;
                case 2:
                    location = "Noida";
                    break;
                case 3:
                    location = "Delhi";
                    break;
                case 4:
                    location = "Chandigarh";
                    break;
                default:
                    System.out.println("Invalid City Selection");
                    continue;
            }

            System.out.println("\nChoose Food Type:");
            System.out.println("Enter 1 for Veg");
            System.out.println("Enter 2 for Non-Veg");

            int opt = sc.nextInt();

            int price = 0;
            String pizzaName = "";

            switch (opt) {

                case 1:
                    System.out.println("\nVeg Pizza Menu");
                    System.out.println("1. Margherita - Rs.199");
                    System.out.println("2. Farmhouse - Rs.249");
                    System.out.println("3. Veg Extravaganza - Rs.299");
                    System.out.println("4. Paneer Makhani - Rs.279");
                    System.out.println("5. Mexican Green Wave - Rs.259");

                    int vegChoice = sc.nextInt();

                    switch (vegChoice) {
                        case 1:
                            pizzaName = "Margherita";
                            price = 199;
                            break;
                        case 2:
                            pizzaName = "Farmhouse";
                            price = 249;
                            break;
                        case 3:
                            pizzaName = "Veg Extravaganza";
                            price = 299;
                            break;
                        case 4:
                            pizzaName = "Paneer Makhani";
                            price = 279;
                            break;
                        case 5:
                            pizzaName = "Mexican Green Wave";
                            price = 259;
                            break;
                        default:
                            System.out.println("Invalid Pizza Option");
                            continue;
                    }
                    break;

                case 2:
                    System.out.println("\nNon-Veg Pizza Menu");
                    System.out.println("1. Chicken Dominator - Rs.349");
                    System.out.println("2. Pepper Barbecue Chicken - Rs.329");
                    System.out.println("3. Chicken Sausage - Rs.319");
                    System.out.println("4. Non-Veg Supreme - Rs.369");
                    System.out.println("5. Chicken Golden Delight - Rs.339");

                    int nonVegChoice = sc.nextInt();

                    switch (nonVegChoice) {
                        case 1:
                            pizzaName = "Chicken Dominator";
                            price = 349;
                            break;
                        case 2:
                            pizzaName = "Pepper Barbecue Chicken";
                            price = 329;
                            break;
                        case 3:
                            pizzaName = "Chicken Sausage";
                            price = 319;
                            break;
                        case 4:
                            pizzaName = "Non-Veg Supreme";
                            price = 369;
                            break;
                        case 5:
                            pizzaName = "Chicken Golden Delight";
                            price = 339;
                            break;
                        default:
                            System.out.println("Invalid Pizza Option");
                            continue;
                    }
                    break;

                default:
                    System.out.println("Invalid Food Option");
                    continue;
            }

            System.out.print("Enter Quantity: ");
            int qty = sc.nextInt();

            totalBill = price * qty;

            // Bill Section
            System.out.println("\n Bill Details:-");
            System.out.println("Your Location is : " + location);
            System.out.println("Pizza Ordered : " + pizzaName);
            System.out.println("Quantity      : " + qty);
            System.out.println("Total Amount  : Rs." + totalBill);

            System.out.print("\nDo you want to place another order? (y/n): ");
            continueOrder = sc.next().charAt(0);

        } while (continueOrder == 'y' || continueOrder == 'Y');

        System.out.println("\nThank you for visiting Qpizza!");
     
    }
}   