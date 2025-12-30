package com.loosecoupling;

interface Payments {
    void pay();
}


class GooglePay1 implements Payments {
    public void pay() {
        System.out.println("Paid via Google Pay");
    }
}


class PhonePe1 implements Payments {
    public void pay() {
        System.out.println("Paid via PhonePe");
    }
}


class PaymentService {
    Payments payment;

    PaymentService(Payments payment) {
        this.payment = payment;
    }

    void makePayment() {
        payment.pay();
    }
}


public class DCouplingDemo {
	  public static void main(String[] args) {
        PaymentService service1 = new PaymentService(new GooglePay1());
        service1.makePayment();

        PaymentService service2 = new PaymentService(new PhonePe1());
        service2.makePayment();
    }
}
   