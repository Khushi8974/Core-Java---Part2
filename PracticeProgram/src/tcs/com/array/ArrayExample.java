package tcs.com.array;
import java.util.Scanner;

public class ArrayExample {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = new int[5];   // array of size 5

        System.out.println("Enter 5 numbers:");

        // Taking input
        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Array Elements are:");

        // Printing array
        for (int i = 0; i < 5; i++) {
            System.out.println(arr[i]);
        }
    }
}

