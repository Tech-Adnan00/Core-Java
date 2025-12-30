package com.oops;
public class SingleInheritence{
 int sum(int a , int b)
 {
	 return a*b;
 }
}
  class Abc extends SingleInheritence   {
	 
	 public static void main(String[] args) {
		Abc obj=new Abc();
		System.out.println(obj.sum(10,20));
	}
	  
 }

