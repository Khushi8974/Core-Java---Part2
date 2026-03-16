package com.tcs.operators;
import java.util.Scanner;
public class IncrementDecrement {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a number: ");
	        int num = sc.nextInt();

	        int preInc, postInc, preDec, postDec;

	        // Pre Increment
	        preInc = ++num;
	        System.out.println("Pre-Increment (++num): " + preInc);

	        // Post Increment
	        postInc = num++;
	        System.out.println("Post-Increment (num++): " + postInc);
	        System.out.println("Value after Post-Increment: " + num);

	        // Pre Decrement
	        preDec = --num;
	        System.out.println("Pre-Decrement (--num): " + preDec);

	        // Post Decrement
	        postDec = num--;
	        System.out.println("Post-Decrement (num--): " + postDec);
	        System.out.println("Value after Post-Decrement: " + num);
	}
}
