package com.array;
import java.util.Arrays;
public class SecondLargestNUmber {
   public static void main(String[] args) {
	 int[]arr={20,70,90,43,24};
	 System.out.println("show array in  sort way");
	 
	 for (int i = 0; i < arr.length; i++) {
		System.out.println(arr[i]);
		Arrays.sort(arr);    
	}
	 
	 int secondLarget=arr[0]; 
	 int largest=arr[0];
	   for (int i = 0; i < arr.length; i++) {
			if (arr[i]>largest) {
				secondLarget=largest;
				largest=arr[i];
			}
	   }
	   System.out.println("SecondLargest="+secondLarget);
	 
   }
}
