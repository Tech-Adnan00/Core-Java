package com.oops;
//Week relationship
class Student {
		
		void m1() {
			System.out.println("Call student class because refrence is student class");
		}
	}

	class Collage {
		Student student;

		public Collage(Student student) {
			this.student = student;
		}

		void m2() {
			student.m1();
		}
	}
// lose binding hoti hai . indepentend  hota hai 
public class Aggresion{
	public static void main(String[] args) {
   Student student=new Student();
   Collage college=new Collage(student);
   college.m2();
	}
}
