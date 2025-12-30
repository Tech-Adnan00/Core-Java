package com.mathlogic;

import java.util.Scanner;

public class BloodDonation {
public static void main(String[] args) {
	Scanner sc =new Scanner(System.in);
	System.out.println("Enter your age");
	int age =sc.nextInt();
	
	if(age>=18) {
		System.out.println("YOU ARE ELIGABLE FOR BLOOD DONATION ");
	}
	else {
		System.out.println("YOU ARE NOT  ELIGABLE FOR BLOOD DONATION ");
	}
}
}
