package com.exception;

public class MyException extends Exception {
	public MyException(String message) {
		super(message);
	}

	static int divide(int a, int b) throws Exception {
		if (b == 0) {
			throw new ArithmeticException("can not divide ");
		}
		return a / b;
	}

	public static void main(String[] args) throws Exception {

		try {
			int result = divide(10, 0);
			System.out.println(result);
		} catch (ArithmeticException e) {
			System.out.println(e.getMessage());

		}
	}
}
