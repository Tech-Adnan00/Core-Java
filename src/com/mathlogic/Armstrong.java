package com.mathlogic;

public class Armstrong {
	public static void main(String[] args) {
		int num=153;
		int sum=0;
		int arm=num;
		while(num!=0) {
			int rem=num%10;
			int digit= rem* rem* rem;
			sum= sum+digit;
			num=num/10;
		}
		if (arm==sum) {
			System.out.println("Armstrong ");
		} else {
            System.out.println("not armstrong");
		}
	}
}
