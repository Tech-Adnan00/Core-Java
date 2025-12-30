package com.oops;

class Airthmatic2 
{
	void sum()
	{
		int  a=10; 
		int b=20;
		System.out.println("result=" +a+b);
	}
}

class Sub1 extends Airthmatic2
{
	@Override
	void sum ()
    {
		int a=10; int b=5; int res=0;
		res=a-b;
		System.out.println(res);
	}
}


public class Overiding2 {
	public static void main(String[] args) {
		Airthmatic2 obj =new Sub1();
		obj.sum();
	}
	
	

}
