package com.array;

import java.util.Scanner;

public class Array2D {
public static void main(String[] args) {
	Scanner sc =new Scanner(System.in);
	int[][]a=new int[3][3];
	int[][] b=new int[3][3];
	
	System.out.println("Enter the input in array ");
	for (int i = 0; i < b.length; i++) {
		for (int j = 0; j < b.length; j++) {
			   a[i][j]=sc.nextInt();
		}
	}
	
	for (int i = 0; i < b.length; i++) {
		for (int j = 0; j < b.length; j++) {
			System.out.print(a[i][j]+"\t");
		}
		System.out.println();
	}
}
}
