package com.bank.main;


	import com.bank.model.*;
	import  com.main.services.Bank;

	import java.util.Scanner;

	public class BankSystemApp {

	    public static void main(String[] args) {

	        Bank bank = new Bank();
	        Scanner sc = new Scanner(System.in);

	        while (true) {
	            System.out.println("\n--- BANK MANAGEMENT SYSTEM ---");
	            System.out.println("1. Create Account");
	            System.out.println("2. Deposit");
	            System.out.println("3. Withdraw");
	            System.out.println("4. Check Balance");
	            System.out.println("5. Exit");

	            int choice = sc.nextInt();

	            switch (choice) {

	                case 1 -> {
	                    System.out.print("Enter holder name: ");
	                    sc.nextLine();
	                    String name = sc.nextLine();

	                    System.out.print("Set 4-digit PIN: ");
	                    int pin = sc.nextInt();

	                    System.out.print("Account Type (1-Savings, 2-Current): ");
	                    int type = sc.nextInt();

	                    BankAccount acc = (type == 1)
	                            ? new SavingAccount(name, pin)
	                            : new CurrentAccount(name, pin);

	                    bank.addAccount(acc);
	                    System.out.println("Account created successfully!");
	                    System.out.println("Account Number: " + acc.getAccountNumber());
	                }

	                case 2 -> {
	                    System.out.print("Enter account number: ");
	                    long accNo = sc.nextLong();
	                    BankAccount acc = bank.findAccount(accNo);

	                    if (acc == null) {
	                        System.out.println("Account not found");
	                        break;
	                    }

	                    System.out.print("Enter PIN: ");
	                    if (!acc.verifyPin(sc.nextInt())) {
	                        System.out.println("Invalid PIN");
	                        break;
	                    }

	                    System.out.print("Enter deposit amount: ");
	                    acc.deposit(sc.nextDouble());
	                    System.out.println("Deposit successful");
	                }

	                case 3 -> {
	                    System.out.print("Enter account number: ");
	                    long accNo = sc.nextLong();
	                   BankAccount acc = bank.findAccount(accNo);

	                    if (acc == null) {
	                        System.out.println("Account not found");
	                        break;
	                    }

	                    System.out.print("Enter PIN: ");
	                    if (!acc.verifyPin(sc.nextInt())) {
	                        System.out.println("Invalid PIN");
	                        break;
	                    }

	                    System.out.print("Enter withdrawal amount: ");
	                    acc.withdraw(sc.nextDouble());
	                    System.out.println("Withdrawal successful");
	                }

	                case 4 -> {
	                    System.out.print("Enter account number: ");
	                    long accNo = sc.nextLong();
	                    BankAccount acc = bank.findAccount(accNo);

	                    if (acc == null) {
	                        System.out.println("Account not found");
	                        break;
	                    }

	                    System.out.print("Enter PIN: ");
	                    if (!acc.verifyPin(sc.nextInt())) {
	                        System.out.println("Invalid PIN");
	                        break;
	                    }

	                    System.out.println("Balance: " + acc.getBalance());
	                }

	                case 5 -> {
	                    System.out.println("Thank you for using Bank System");
	                    sc.close();
	                    System.exit(0);
	                }

	                default -> System.out.println("Invalid choice");
	            }
	        }
	    }

}
