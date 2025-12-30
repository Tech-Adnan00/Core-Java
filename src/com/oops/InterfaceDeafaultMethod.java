package com.oops;

interface One{
	default void show() {
		System.out.println("Hello");
	}
}

interface Two{
	default void show() {
		System.out.println("Hello");
	}
}

public class InterfaceDeafaultMethod implements One,Two {
    @Override
    public void show() {
	One.super.show();
}
    
    public static void main(String[] args) {
	InterfaceDeafaultMethod obj=new InterfaceDeafaultMethod();
	obj.show();
    }
}
	