package com.array;

import java.util.Scanner;

public class ArraySum {
	public static void main(String[] args) {
		
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the size of array ");
		int size=sc.nextInt();
		int[] array=new int[size];
		
		System.out.println("enter the element in array ");
		for (int i = 0; i < array.length; i++) {
			array[i]=sc.nextInt();
		}
		
		System.out.println("sum the array ");
		int sum=0;
		for (int i = 0; i < array.length; i++) {
			sum=sum+array[i];
		}
		System.out.println(sum );
		
		
	}

}