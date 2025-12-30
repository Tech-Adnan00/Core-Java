package com.oops;
class Airthmatic 
{
	void sum()
	{
		int  a=10; 
		int b=20;
		System.out.println("result=" +a+b);
	}
}

class Sub extends Airthmatic
{
	@Override
	void sum ()
    {
		int a=10; int b=5; int res=0;
		res=a-b;
		System.out.println(res);
	}
}


public class Overiding {
	public static void main(String[] args) {
		Airthmatic obj =new Sub();
		obj.sum();
	}
	
	

}
