package com.tcs.loopingstatement;
import java.util.Scanner;
public class LoopingStatement {
	
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a number: ");
	        int n = sc.nextInt();

	        // FOR LOOP
	        System.out.println("\nNumbers using FOR loop:");
	        for (int i = 1; i <= n; i++) {
	            System.out.print(i + " ");
	        }

	        // WHILE LOOP
	        System.out.println("\n\nNumbers using WHILE loop:");
	        int i = 1;
	        while (i <= n) {
	            System.out.print(i + " ");
	            i++;
	        }

	        // DO-WHILE LOOP
	        System.out.println("\n\nNumbers using DO-WHILE loop:");
	        int j = 1;
	        do {
	            System.out.print(j + " ");
	            j++;
	        } while (j <= n);

	        sc.close();
	    }
	}