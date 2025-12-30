package com.oops;

public class Encapsul {
	private String name;
	private int age;
	
	public void setName(String name) {
		this.name=name;
	}
	public String getName() {
		return name;
	}
	
	public void setAge(int age) {
		if(age > 0) {
	        this.age = age;
	    } else {
	        System.out.println("Invalid age");
	    }
	}
	
	public int getAge() {
		return age;
	}
	
	public static void main(String[] args) {
		Encapsul obj =new Encapsul();
		obj.setName("shivam");
		obj.setAge(0);
		System.out.println(obj.getName()+ "\n" + obj.getAge());
	}

}
