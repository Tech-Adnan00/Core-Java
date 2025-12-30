package com.oops;

interface A {
    default void show() {
        System.out.println("A's show method");
    }
}

interface B {
   default void show() {
        System.out.println("B's show method");
    }
}

class Test implements A, B {
    @Override
    public void show() {
        A.super.show(); // ✅ Calls A's method
        
        B.super.show(); // ✅ Calls B's method
       System.out.println("Test class method");
    }

    public static void main(String[] args) {
        A obj = new Test();
        obj.show();
    }
}
