package com.exception;
class Bank{
	int balance=5000;
	void withdraw(int amount) throws Exception {
		if(amount > balance) {
			throw new Exception("Iefficint Balance..");
		}
		else {
			System.out.println("Successfull..");
		}
	}
}
public class UserException {

	public static void main(String[] args) throws Exception {
		Bank bank=new Bank();
		bank.withdraw(7000);

	}

}
