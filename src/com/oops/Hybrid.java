package com.oops;

interface Son{
	 void method();
	
}
interface Daughter{  
	 void method();
}

class C implements Son,Daughter{
	public void method() {
	System.out.println("implementation of interface method ");
	}
	
	public void show() {
		System.out.println("show method ");
		
	}
	
	public void display() {
		System.out.println("show the display value ");
	}
	
}
class D extends C{
	public void output() {
		System.out.println("hello to everyone ");
	}
}
public class Hybrid {
    public static void main(String[] args) {
		D obj=new D();
		obj.output();
		obj.display();
		obj.show();
		obj.method();
		
	}
}


