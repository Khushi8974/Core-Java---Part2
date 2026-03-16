package com.tcs.loopingstatement;
import java.util.Scanner;
public class NestedLoop {
	    public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);
	      
	        System.out.print("Enter number of rows: ");
	         int rows = sc.nextInt();

	         // Nested loop for character pattern
	             for (int i = 1; i <= rows; i++) {
	                char ch = 'A';
	                    
	                 for (int j = 1; j <= i; j++) {
	                        System.out.print(ch + " ");
	                        ch++;
	                    }

	                    System.out.println();
	                }
	            }
	        }
