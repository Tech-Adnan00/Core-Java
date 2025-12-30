package com.array;



import java.util.Scanner;

public class  UserInputEvenandOdd {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] array = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            if (array[i] % 2 == 0) {
                System.out.println("Even = " + array[i]);
            } else {
                System.out.println("Odd  = " + array[i]);
            }
        }

        sc.close();
    }
}
