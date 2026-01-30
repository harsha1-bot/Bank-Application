package com.bank.model;

public class BankAccount {
	 private static long accountCounter = 100000; 
	    private long accountNumber;
	    private String holderName;
	    private double balance;
	    private int pin;

	    public BankAccount(String holderName, int pin) {
	        this.accountNumber = ++accountCounter;
	        this.holderName = holderName;
	        this.pin = pin;
	        this.balance = 0;
	    }

	    public long getAccountNumber() {
	        return accountNumber;
	    }

	    public boolean verifyPin(int inputPin) {
	        return this.pin == inputPin;
	    }

	    public double getBalance() {
	        return balance;
	    }

	    public void deposit(double amount) {
	        if (amount <= 0) {
	            throw new IllegalArgumentException("Amount must be positive");
	        }
	        balance += amount;
	    }

	    public void withdraw(double amount) {
	        if (amount <= 0) {
	            throw new IllegalArgumentException("Amount must be positive");
	        }
	        if (balance - amount < 0) {
	            throw new IllegalArgumentException("Insufficient balance");
	        }
	        balance -= amount;
	    }

	    public void displayDetails() {
	        System.out.println("Account No: " + accountNumber);
	        System.out.println("Holder Name: " + holderName);
	        System.out.println("Balance: " + balance);
	    }
}
