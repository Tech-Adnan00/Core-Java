package com.basic;

public class Type{
String name(String name) {
	
	 return name;
	 
}
 public static void main(String[] args)
 {
	Type obj=new Type();
	System.out.println(obj.name("ADNAN"));
	
	//or 
	String nam=obj.name("ADNAN");
	System.out.println(nam);
	
}
}