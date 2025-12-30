package com.oops;

 abstract class Abs
 {
 abstract void show();

void display() {
	System.out.println("hello");
} 
}
class Cat extends Abs{
	
	void show() {
		
		System.out.println("hello my name is adnan ");
	}
}
public class Abstraction{
	public static void main(String[] args) {
		Cat obj=new Cat();
		obj.show();
		obj.display();
	}
}