package com.kodewala.abstractexample;

public class SavingAccount extends Account{

	double intrestRate = 5.0;
	
	SavingAccount(double balance) {
		super(balance);
	}
	
	void calculateIntrest() {
		double intrest = (balance * intrestRate) / 100;
		balance += intrest;
		System.out.println("Intrest added: "+ intrest);
	}

}
