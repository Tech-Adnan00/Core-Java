package com.loosecoupling;

  interface Animal1 {
	void show();
}
  
  class Dog1 implements Animal1{

	@Override
	public void show() {
		System.out.println("Dog is barking ");
	}
  }
  
  class Cat1 implements Animal1{

	@Override
	public void show() {
		System.out.println("cat is byting ");
		
	}
  }
 
 class Run{
	 Animal1 animal;
	 public Run(Animal1 animal) {
		this.animal=animal;
 } 
	 void display() {
		 animal.show();
	 }
	 }

public class LooseCoupling {
	public static void main(String[] args) {
		Dog1 dog =new Dog1();	
		Cat1 cat =new Cat1();
		Run run=new Run(cat);
		Run run1=new Run(dog);
		run.animal.show();
		run1.animal.show();
		
	
	}

}
