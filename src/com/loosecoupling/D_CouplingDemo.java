package com.loosecoupling;

import java.util.Scanner;

interface Payment {
    void pay();
}


class GooglePay implements Payment {
    public void pay() {
        System.out.println("Paid via Google Pay");
    }
}


class PhonePe implements Payment {
    public void pay() {
        System.out.println("Paid via PhonePe");
    }
}

class Patym implements Payment {
    public void pay() {
        System.out.println("Paid via Patym");
    }
}

class SuperMoney implements Payment {
    public void pay() {
        System.out.println("Paid via Patym");
    }
}

class BhimUpi implements Payment {
    public void pay() {
        System.out.println("Paid via BhimUpi");
    }
}

class Navy implements Payment {
    public void pay() {
        System.out.println("Paid via Navy");
    }
}

class Pop implements Payment {
    public void pay() {
        System.out.println("Paid via Pop");
    }
}

public class D_CouplingDemo {
	void pay(Payment payment)
	{
		payment.pay();
	}
    public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the choice ");
	String choice =sc.nextLine();
    	if(choice.equals("GooglePay"))
    	{
    		D_CouplingDemo couplingDemo = new D_CouplingDemo();
        	couplingDemo.pay(new GooglePay());
    	}
    	else if(choice.equals("PhonePe"))
    	{
    		D_CouplingDemo couplingDemo = new D_CouplingDemo();
        	couplingDemo.pay(new PhonePe());
    	}
    	
    	else if(choice.equals("Patym"))
    	{
    		D_CouplingDemo couplingDemo = new D_CouplingDemo();
        	couplingDemo.pay(new Patym());
    	}
    	else if(choice.equals("SuperMoney"))
    	{
    		D_CouplingDemo couplingDemo = new D_CouplingDemo();
        	couplingDemo.pay(new SuperMoney());
    	}
    	else if(choice.equals("Navy"))
    	{
    		D_CouplingDemo couplingDemo = new D_CouplingDemo();
        	couplingDemo.pay(new Navy());
    	}
    	else if(choice.equals("Pop"))
    	{
    		D_CouplingDemo couplingDemo = new D_CouplingDemo();
        	couplingDemo.pay(new Pop());
    	}
    	else {
    		System.out.println("Please choose payment method");
    	}
    }
}
