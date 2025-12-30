package com.oops;
class Human
{
	
	void show()
	         {
	            System.out.println("Hello");
	         }
}
class baby extends Human{
	void show() {
		          System.out.println("byee");
	            }
}

public class Overriding {
public static void main(String[] args) {
	Human obj=new baby();
	obj.show();
}
}



