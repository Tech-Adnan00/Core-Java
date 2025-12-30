package com.oops;

class College{
	String name ;
	int rollNo;
	public College(String name,int rollNo ) {
		
		this.name=name;
     	this.rollNo=rollNo;
	}
}

class Managment{
	String address;
	
	College c;
	public Managment(String address) {
       c=new College("Adnan",20);
       this.address=address;
     }
	
	
	
	void show() {
		System.out.println("Name    :"+c.name);
		System.out.println("RollNo  :"+c.rollNo);
		System.out.println(address);
	}
}

public class CompositionOrStrongBinding {
 public static void main(String[] args) {
	Managment obj=new Managment("Basti");
	obj.show();
}
}
