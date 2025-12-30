package com.array;

import java.util.Scanner;

public class ArrayMaximmum {
  public static void main(String[] args) {
	Scanner sc =new Scanner(System.in);
	
	System.out.println("Enter the Size of Array");
	int size=sc.nextInt();
	int[] array = new int[size];
	
	System.out.println("Enter The Element in array ");
	for (int i = 0; i < array.length; i++) {
		array[i]=sc.nextInt();
	}
	
	System.out.println("Show max element in array ");
	int max=array[0];
	for (int i = 0; i < array.length; i++) {
		 if (array[i]>max) {
			max=array[i];
		}
	}
	System.out.println("Max Element in array="+max);
}
}
