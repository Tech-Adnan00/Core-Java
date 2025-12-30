package com.array;

import java.util.Scanner;

class UserDefinedArray {
	
	public static void main(String[] args) {
		
       Scanner sc= new Scanner(System.in);
       System.out.println("Enter the Size of Array");
       int size=sc.nextInt();
       
       int[] array =new int[size];
       
       System.out.println("enter the  element in array ");
       
       for(int i=0;  i<size ;i++) {
    	   array[i]=sc.nextInt();     
    	   }
       System.out.println("Show ARRAY LIS");
       for(int i=0;  i<size ;i++) {
    	   System.out.println(array[i]);     
    	   }
       
	}

}
