
package com.oops;
/*
 * * public class ReverseNum{ public static void main(String[] args) { int
 * num=121; int rev=0; while (num!=0) { int modul=num%10; rev=rev*10+modul;
 * num/=10; } System.out.println(rev);
 * 
 * } }
 */

//

// polindrome no;
//public class ReverseNum {
//	public static void main(String[] args) {
//		int num=121;
//		int num2=num;
//		int rev=0;
//		while (num!=0) {
//		int modul=num%10;
//		rev=rev*10+modul;
//		num/=10;
//		
//		}
//		if(num2==rev) { 
//			System.out.println("Palindrome number");
//		}
//		else {
//			System.out.println("not a palindrome num");
//		}
//	}
//}



/*
 * public class ReverseNum{ public static void main(String[] args) { int a=10;
 * int b=20;
 * 
 * int temp=0;
 * 
 * temp=a; a=b; b=temp;
 * 
 * a=a+b;//30 b=a-b;//10 a=a-b;//20 System.out.println(a);
 * System.out.println(b); } }
 */

//public class ReverseNum{
/*
 * interface Z{ void show(); } interface X{ void sound(); } class Y implements
 * Z,X{ public void show() { System.out.println("adnan"); } public void sound()
 * { System.out.println("rayyan"); } } public class ReverseNum{ public static
 * void main(String[] args) { Y i=new Y(); i.show(); i.sound(); } }
 */

class ReverseNum{
	public static void main(String[] args) {
		int array[]= {1,2,3,4,5,6,7,8,9,1,2,3,4};
	for (int i = 0; i < array.length; i++) {
		 if (i<array.length-4) {
			System.out.print("x");
		}
		 else {
			 System.out.print(array[i]);
		 }
	}
}
	}
