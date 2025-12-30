package com.oops;



interface Father{
	void showFather();
	void Son();	
}

interface Mother{
	void showFather();
}


class GrandFather implements Father,Mother
{

	public void showFather() 
	{
		System.out.println("my name is adnan");
	}
	
	//public void showMother() {
		//System.out.println("i am from basti");
//	}
	public void Son() {
		System.out.println("I am a bca student");
	}


	
	
}

public class MultipleInheritence1 {

	public static void main(String[] args) {
		Father obj=new GrandFather();
		obj.showFather();
		//obj.showMother();
		obj.showFather();
		
		

	}

}
