package com.array;

public class ArrrayInsert {
  public static void main(String[] args) {
	int[] arr=new int[6];
	int n=5;
	arr[0]=10;
	arr[1]=20;
	arr[2]=30;
	arr[3]=40;
	arr[4]=50;
	 int element=25;
	 int index=2;
	 System.out.println("original array ");
	 for (int i = 0; i < arr.length; i++) {
		 System.out.println(arr[i]);
		
	}
	 
	 for (int i = n; i >index; i--) {
		  arr[i]=arr[i-1];
		
	}
	  arr[index]=element;
	  n++;
     System.out.println("after insertion ");
	 for (int i = 0; i < n; i++) {
		System.out.println(arr[i]);
	}
	
}
}