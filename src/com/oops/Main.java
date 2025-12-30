package com.oops;

 abstract class AbstractExample
 {
	 
	String name_adddress;
	
	abstract void method(); //Abstract Method with no body
	
	void show(String name_adddress) // Concreate method with no body 
	{
		this.name_adddress=name_adddress;
		System.out.println("welcome to the arc colllege ");
	}
}
 
 class Example extends AbstractExample
 {
	 void method() 
	 {
	 
		 System.out.println("hide the data ");
	 }
 }	 
 
public  class Main
 {
	 public static void main(String[] args) 
	 
	{
		 Example obj =new Example();
		 obj.method();
		 obj.show("kanpur");
		// System.out.println(obj.name_adddress="kanpur");
	}
 }
