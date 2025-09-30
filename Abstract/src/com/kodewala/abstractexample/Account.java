package com.kodewala.abstractexample;

abstract class Account {
	double balance;
	
	Account(double balance){
		this.balance = balance;
	}
	
	abstract void calculateIntrest();
	
	void showBalance() {
		System.out.println("current balance: "+ balance);
	}
}
