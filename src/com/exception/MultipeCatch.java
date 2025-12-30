
  package com.exception;
 /* 
 * public class MultipeCatch { public static void main(String[] args) { try {
 * int b=10/0; int a[]=new int[3]; System.out.println(a[4]); }
 * catch(ArithmeticException e) { System.out.println(e.getMessage()); }
 * catch(ArrayIndexOutOfBoundsException e) { System.out.println(e.getMessage());
 * } catch(Exception e) { System.out.println(e.getMessage()); }
 * System.out.println("continuous");
 * 
 * 
 * }
 * 
 * }
 */

public class MultipeCatch{
    public static void main(String[] args) {
        try {
            int a = 10 / 0;          // ArithmeticException
            int arr[] = new int[3];
            System.out.println(arr[5]); // ArrayIndexOutOfBoundsException
        } catch (ArithmeticException e) {
            System.out.println("Handled: " + e);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Handled: " + e);
        }
        System.out.println("Program continues...");
    }
}
