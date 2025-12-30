package com.array;

import java.util.Scanner;

public class BubbleSort {
	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
		 System.out.println("Enter the size of Array ");
		 int size=sc.nextInt();
		 
		
		 System.out.println("Enter the element in array");
		 int[]arr=new int[size];
		 for (int i = 0; i < arr.length; i++) {
		        arr[i]=sc.nextInt();
		}
//		 System.out.println("disply the array ");
//		 for (int i = 0; i < arr.length; i++) {
//			System.out.println(arr[i]);
//		}
		 
		 for (int i = 0; i < arr.length-1; i++) {
			for (int j = 0; j < arr.length-1; j++) {
				if (arr[j]>arr[j+1]) {
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
				
			}
		}
	 System.out.println("shorted array ");
	 for (int i = 0; i < arr.length; i++) {
		System.out.println(arr[i]);
	}
	

	

	
		
	}

}
