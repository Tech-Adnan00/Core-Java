// First way to instialize the object value by instance variable 

package com.oops;
public class ObjectInitialize {
	String color;
	int age;
	public static void main(String[] args) {
		ObjectInitialize obj=new ObjectInitialize();
		obj.color="black";
		obj.age=10;
		System.out.println(obj.color);
		System.out.println(obj.age);
	}

}
