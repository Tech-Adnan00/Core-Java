package com.oops;

public class Inheri {

protected void show() {
	 System.out.println("super class");
 }
}
 
 class Adot extends Inheri{
	 public static void main(String[] args) {
		Adot ojb=new Adot();
		ojb.show();
	}
 }
