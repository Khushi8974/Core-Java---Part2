package com.tcs.UserInput;
import java.util.Scanner;

public class TrainTicketBooking {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String trainName = "";
        String source = "";
        String destination = "";
        String travelClass = "";
        String passengerName = "";

        byte age = 0;
        int ticketPrice = 0;
        int totalAmount = 0;
        boolean paymentDone = false;

        System.out.println("=========== WELCOME TO TRAIN BOOKING SYSTEM ===========");

        while (true) {

            System.out.println("\n1. Select Train");
            System.out.println("2. Enter Passenger Details");
            System.out.println("3. View Ticket");
            System.out.println("4. Make Payment");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                // -------- SELECT TRAIN --------
                case 1:

                    System.out.println("\nAvailable Trains:");
                    System.out.println("1. Rajdhani Express");
                    System.out.println("2. Shatabdi Express");
                    System.out.println("3. Duronto Express");
                    System.out.println("4. Vande Bharat");

                    int trainChoice = sc.nextInt();

                    switch (trainChoice) {
                        case 1:
                            trainName = "Rajdhani Express";
                            break;
                        case 2:
                            trainName = "Shatabdi Express";
                            break;
                        case 3:
                            trainName = "Duronto Express";
                            break;
                        case 4:
                            trainName = "Vande Bharat";
                            break;
                        default:
                            System.out.println("Invalid Train!");
                            continue;
                    }

                    sc.nextLine(); 

                    System.out.print("Enter Source Station: ");
                    source = sc.nextLine();

                    System.out.print("Enter Destination Station: ");
                    destination = sc.nextLine();

                    System.out.println("\nSelect Class:");
                    System.out.println("1. Sleeper - 500");
                    System.out.println("2. AC - 1200");
                    System.out.println("3. General - 200");

                    int classChoice = sc.nextInt();

                    switch (classChoice) {
                        case 1:
                            travelClass = "Sleeper";
                            ticketPrice = 500;
                            break;
                        case 2:
                            travelClass = "AC";
                            ticketPrice = 1200;
                            break;
                        case 3:
                            travelClass = "General";
                            ticketPrice = 200;
                            break;
                        default:
                            System.out.println("Invalid Class!");
                            continue;
                    }

                    totalAmount = ticketPrice;
                    paymentDone = false;

                    System.out.println("Train Selected Successfully!");
                    break;

                // -------- PASSENGER DETAILS --------
                case 2:

                    sc.nextLine();

                    System.out.print("Enter Passenger Name: ");
                    passengerName = sc.nextLine();

                    System.out.print("Enter Age: ");
                    age = sc.nextByte();

                    System.out.println("Passenger Details Saved!");
                    break;

                // -------- VIEW TICKET --------
                case 3:

                    if (trainName.equals("") || passengerName.equals("")) {
                        System.out.println("Booking Incomplete!");
                    } else {
                        System.out.println("\n========= TICKET =========");
                        System.out.println("Train: " + trainName);
                        System.out.println("From: " + source);
                        System.out.println("To: " + destination);
                        System.out.println("Class: " + travelClass);
                        System.out.println("Passenger: " + passengerName);
                        System.out.println("Age: " + age);
                        System.out.println("Amount: Rs. " + totalAmount);
                        System.out.println("Payment Status: " + (paymentDone ? "PAID" : "PENDING"));
                    }
                    break;

                // -------- PAYMENT --------
                case 4:

                    if (totalAmount == 0) {
                        System.out.println("No Booking Found!");
                        break;
                    }

                    if (paymentDone) {
                        System.out.println("Payment Already Completed!");
                        break;
                    }

                    System.out.println("\nSelect Payment Method:");
                    System.out.println("1. Cash");
                    System.out.println("2. Card");
                    System.out.println("3. QR Code");

                    int paymentChoice = sc.nextInt();

                    switch (paymentChoice) {

                        // ---- CASH ----
                        case 1:
                            System.out.println("Cash Payment Successful!");
                            paymentDone = true;
                            break;

                        // ---- CARD WITH 4 DIGIT PIN ----
                        case 2:

                            System.out.print("Enter 4-digit Card PIN: ");
                            int pin = sc.nextInt();

                            if (pin >= 1000 && pin <= 9999) {
                                System.out.println("Verifying PIN...");
                                System.out.println("Card Payment Successful!");
                                paymentDone = true;
                            } else {
                                System.out.println("Invalid PIN! Must be exactly 4 digits.");
                                System.out.println("Payment Failed.");
                            }
                            break;

                        //  QR CODE
                        case 3:

                            System.out.println("\nScan the QR Code Below:\n");
                            for (int i = 1; i <= 8; i++) //rows
                            {          
                                for (int j = 1; j <= 8; j++)   // columns
                                {     

                                    // Border
                                    if (i == 1 || i == 8 || j == 1 || j == 8) {
                                        System.out.print("* ");
                                    }

                                    // Inner square (small QR block)
                                    else if (i >= 3 && i <= 6 && j >= 3 && j <= 6) {
                                        System.out.print("* ");
                                    }

                                    else {
                                        System.out.print("  ");
                                    }
                                }
                                System.out.println();
                            }

                            System.out.println("\nQR Payment Successful!");
                            paymentDone = true;
                            break;

                        default:
                            System.out.println("Invalid Payment Option!");
                    }
                    break;

                // --- EXIT ---
                case 5:
                    System.out.println("Thank You for Using Train Booking System!");
             
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}