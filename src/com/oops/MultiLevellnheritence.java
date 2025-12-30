package com.oops;
 class Country 
 {
	 void show1()
	 {
		System.out.println("super class");
	 }		 
 }
 
 class India extends Country
 {
	 
	 void show2() 
	 {
		 System.out.println("base class");
	 }
 }
 
 
 class Mumbai extends India
 {
	 void show3() 
	 {
		System.out.println("sub base class"); 
	 }
 }
 
 
public class MultiLevellnheritence
{
	public static void main(String[] args)
	{
		Mumbai obj =new Mumbai();
		obj.show3();
		obj.show2();
		obj.show1();
	}
}

