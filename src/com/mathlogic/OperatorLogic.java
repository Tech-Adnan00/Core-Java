package com.mathlogic;

public class OperatorLogic {
  public static void main(String[] args) {
	int a=1;
	int b=2;
	
	int c =a++   +  ++b;
	int k=a+b;
	System.out.println(k);
	System.out.println(a);
	for (int i = 0; i < 3; i++) {
		 a=a++  +  ++b;
		 b=b++  +  ++a;
	}
	System.out.println(a);
	System.out.println(b);
}
}
