package com.oops;

class Animal{
    int hello(int a,int b)
        {
    	  return a+b;
    	}
}
class Dog extends Animal{
     int hello(int c){
    	 return c;
		
	}
	
}

public class Inheritenc {
	public static void main(String[] args) {
		Dog obj =new Dog();
		System.out.println(obj.hello(10, 20));
		obj.hello(1);
}

}
