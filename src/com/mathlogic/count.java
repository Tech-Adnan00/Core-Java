package com.mathlogic;

public class count {
 public static void main(String[] args) {
	int num=123456789;
	 int count=0;
	while (num!=0) {
		int remi=num%10;
		count++;
		num=num/10;  
		
	}
	System.out.println(count);
}
}
