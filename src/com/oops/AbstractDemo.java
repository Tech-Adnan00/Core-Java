package com.oops;
abstract class Vechale
{
int tyree;

abstract void start(); 

void show (){
System.out.println("car is good ");
}
}

  class Car extends Vechale{
	  
	  Car(int tyree){
		  super.tyree=tyree;
		System.out.println(this.tyree);
	  }

void start()
{
System.out.println("start with  key ");
}
}

public class AbstractDemo{
public static void main(String[]args){
Car obj=new Car(10);
obj.show();
obj.start();
}
}
