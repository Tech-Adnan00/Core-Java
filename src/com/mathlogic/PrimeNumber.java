package com.mathlogic;

public class PrimeNumber {
	public static void main(String[] args) {
		int num=7;
		int temp=0;

		
		for (int i = 1; i<=num; i++) {
			if (num%i==0) {
				temp=temp+1;
			}
		}
		if (temp==2) {
			System.out.println(num +"prime Number");
		}
		else {
			System.out.println(num  + " Not Prime Number");
		}
	}

}
