 package com.oops;

public class Overloading1 {

	void sum(int a , int b) {
		
		System.out.println(a+b);
		
	}
	
	void sum(double  d, double e, double f) {
		System.out.println(d+e+f);
	}
	
	void sum(int a,float b) {
		System.out.println(a+b);
	}
	public static void main(String[] args) {
		Overloading1 obj=new Overloading1();
		obj.sum( 10, 20);
		obj.sum(2.4, 1.1,3.3);
		obj.sum(1, 1.5f);
	}
}