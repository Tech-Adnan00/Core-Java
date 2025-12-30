package com.oops;

import java.util.Scanner;

class Encapsulation   {

	private int age;
	private String name;

	public void setAge(int age) {
		this.age = age;
	}

	public int getAge() {
		return age;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}
    

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the age");
		int age=sc.nextInt();
		System.out.println("enter the name");
		String name=sc.next();
		
		Encapsulation obj = new Encapsulation();
		obj.setAge(age);
		obj.setName(name);
		System.out.println(obj.getAge());
		System.out.println(obj.getName());


	}
}
