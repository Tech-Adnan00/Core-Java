package com.exception;

public class ExampleThrow {
	 public static void  checkAge(int age) throws Exception {
		 if (age<18) {
			 throw new Exception("not eligible for vote");
		}
		 else {
		 System.out.println("eligible for vote ");
	 }
	 }
	 

	public static void main(String[] args)   {
		//ExampleThrow obj=new ExampleThrow();
		try {
			ExampleThrow.checkAge(17);
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}

}
