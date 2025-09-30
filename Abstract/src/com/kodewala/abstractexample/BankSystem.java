package com.kodewala.abstractexample;

public class BankSystem {

	public static void main(String[] args) {
		Account saving = new SavingAccount(1000);
		saving.showBalance();
		saving.calculateIntrest();
		saving.showBalance();
		System.out.println("....................");
		
		Account current = new CurrentAccount(3000);
		current.showBalance();
		current.calculateIntrest();
		current.showBalance();
	}

}
