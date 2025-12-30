package com.array;

public class ReverseArray {
	
	public static void main(String[] args) {
		
		int[]array= {1,2,3,4,5,6,7,8};
		
		//for (int i = 0; i < array.length; i++) 
			
		
		for (int i = array.length-1;i>=0; i--)
		{
			System.out.println("Element"+(i+1)+":"+array[i]);
			//System.out.println();
		}
	}

}
