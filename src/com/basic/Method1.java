// second way to instiliaze the object value by method 
package com.basic;
public class Method1 {
	   String color;
	   int age;
	    void state(String c,int a ){
	    	color=c;
	    	age=a;	
	    }public Method1() {
			// TODO Auto-generated constructor stub
		}
	    void display() {
	    	System.out.println(color);
	    	System.out.println(age);
	    }
	    
	    public static void main(String[] args) {
			Method1 obj=new Method1();
			obj.state("red",10);
			obj.display();
		}

}
