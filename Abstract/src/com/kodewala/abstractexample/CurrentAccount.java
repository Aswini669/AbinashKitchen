package com.kodewala.abstractexample;

public class CurrentAccount extends Account{

	CurrentAccount(double balance) {
		super(balance);
	}

	@Override
	void calculateIntrest() {
		System.out.println("No intrest for current Account..");
	}

}
