package com.loosecoupling;
interface Paymen{
    void pay();
}

class GooglePa implements Paymen {
    public void pay() {
        System.out.println("Paid via Google Pay");
    }
}

class PhoneP implements Paymen {
    public void pay() {
        System.out.println("Paid via PhonePe");
    }
}

public class CouplingDemo {
	void pay(Paymen  payment)
	{
		payment.pay();
	}
    public static void main(String[] args) {
    	CouplingDemo couplingDemo =new CouplingDemo();
    	couplingDemo.pay(new GooglePa());
		couplingDemo.pay(new PhoneP());
		

    }
}
