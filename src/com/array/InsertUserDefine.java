package com.array;
import java.util.Scanner;

public class InsertUserDefine {
    public static void main(String[] args) {
	  Scanner sc = new Scanner(System.in );
	  int size=sc.nextInt();
    	int[] arr=new int[size+1];
	for (int i = 0; i < arr.length; i++) {
		  arr[i]=sc.nextInt();
	}
	
	System.out.println("Insert  the element in array ");
	int element=sc.nextInt();
	
	System.out.println("enter the position ");
	int position=sc.nextInt();
	
	if (position < 0 || position > size) {
	    System.out.println("Invalid position!");
	    return;
	}

	
	for (int i = size; i>position; i--) {
		  arr[i]=arr[i-1];
	     }
	      arr[position]=element;
	      
	      System.out.println("after the insert array");
	      for (int i = 0; i < size; i++) {
	    	   System.out.println(arr[i]);
			
		}
	      sc.close();
	}
}

