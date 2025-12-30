package com.oops;

interface Lion
{
	public static final String name="adnan"; // by default public static final 
	  void fly(); 	 
}

interface Bird
{
	void fly();
	
	
}  			

class Bat implements Lion,Bird
{
	public void fly() 
	{
		System.out.println("bat is eating");
	}
	 public void view()
	 {
		 System.out.println("bat is flying ");
	 }
}

public class MultipleInheritence {
	public static void main(String[] args) {  
		Bat obj=new Bat();
		obj.fly();
		System.out.println("Name="+Lion.name);
		
	}
}
