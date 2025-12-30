package com.mathlogic;

public class SwapTwo {
public static void main(String[] args) {
    int a=10;
    int b=20;
//    int temp=0; 
//    temp=a;
//    a=b;
//    b=temp;
//    System.out.println(a+"   "+b);
 
//    or second Way 
    
    a=a+b;
    b=a-b;
    a=a-b;
    System.out.println(a);
    System.out.println(b);
	
}
}
