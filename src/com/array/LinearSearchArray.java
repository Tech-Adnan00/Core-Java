package com.array;

import java.util.Scanner;

public class LinearSearchArray {
  public static void main(String[] args) {
	  Scanner  sc = new Scanner(System.in);
		System.out.println("Enter the  size of array");
		int size=sc.nextInt();
		int[] array =new int[size];
		
		//
		
		System.out.println("Enter the element in array ");
		for (int i = 0; i < array.length; i++) {
			System.out.print("Element " + (i + 1) + ": ");
			array[i]=sc.nextInt();
		}
		
		  //
		
		  System.out.print("Enter the element to search: ");
	        int search= sc.nextInt();
	        
	        
	        boolean found=true;
	        for (int i = 0; i < array.length; i++) {
				 if (array[i]==search) {
					 System.out.println("Element " + search + " found at index " + i);
					 found=true;
					 break;
				}
			}
	        
	        if (!found) {
	            System.out.println("Element " + search + " not found in the array.");
	        }

	        sc.close();
	        
}
}
