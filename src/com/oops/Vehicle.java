package com.oops;

abstract class VehicleTest {
   
	int tyree=4;
	
	abstract void start();
	
	void show() {
		System.out.println("Car is Good");
	}
	
}

class Truck extends VehicleTest{

	@Override
	void start() {
		System.out.println("Car Start with Key");	
	}
	
	int sum(int a ,int b) {
		return a+b;
	}
}

public class Vehicle{
	public static void main(String[] args) {
	 Truck obj =new Truck();
	 
	 obj.start();
	 obj.show();
     System.out.println(obj.tyree);
	 System.out.println(obj.sum(10, 20));
	}
}