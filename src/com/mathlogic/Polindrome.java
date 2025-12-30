package com.mathlogic;

public class Polindrome {
	public static void main(String[] args) {
		int num=121;
	   int temp=num; 
		int sum=0;
		
		while (num!=0) {
			 int remd=num%10;
			 
			 sum=(sum*10)+remd;
			 num=num/10;
		}
		if (temp==sum) {
			System.out.println("number is polindrome");
		} else {
            System.out.println("number  is not poolindrome ");
		}
	}

}
