package com.oops;
public class ConstructorChaning {
	
	ConstructorChaning(int a,String name,char Vowel ) {
		this(a,name);
		System.out.println("hello");	
	}
	
	ConstructorChaning(int a ,String name ){
		this(a); 
		System.out.println("BYE ");
	}
	
	ConstructorChaning(int a){
		this();
		System.out.println("hI");
	}
	ConstructorChaning(){
		System.out.println("hey");
	}
	public static void main(String[] args) {
		ConstructorChaning obj=new ConstructorChaning(1,"deepak",'c');
	}
}
