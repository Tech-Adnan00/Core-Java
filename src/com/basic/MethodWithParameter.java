package com.basic;

public class MethodWithParameter {
	int add(int a, int b) 
	{
		
		
		return a+b;
		
	}
	public static void main(String[] args) {
		MethodWithParameter obj=new MethodWithParameter();
		//System.out.println(obj.add(10, 20));
		int result=obj.add(11,20);
		System.out.println("sum="+result);
	}

}
