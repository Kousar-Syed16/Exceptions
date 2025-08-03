package com.codegnan.exceptions;

import java.util.Scanner;

//Custom Exceptions
class InvalidPinException extends Exception {
	public InvalidPinException(String message) {
		super(message);
	}
}

class InvalidAmountException extends Exception {
	public InvalidAmountException(String message) {
		super(message);
	}
}

class InsufficientFundsException extends Exception {
	public InsufficientFundsException(String message) {
		super(message);
	}
}

public class ATMSystem {
	  public static int PIN = 1234;
	  public static double balance = 1000.0;

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int attempts = 0;

		// PIN verification
		while (attempts < 3) {
			System.out.print("Enter 4-digit PIN: ");
			int enteredPin = scanner.nextInt();
			if (enteredPin == PIN) {
				showMenu(scanner);
				return;
			} else {
				attempts++;
				System.out.println("Incorrect PIN. Attempts left: " + (3 - attempts));
			}
		}

		try {
			throw new InvalidPinException("Too many incorrect attempts. Exiting...");
		} catch (InvalidPinException e) {
			System.out.println(e.getMessage());
		}
	}

	// Menu for ATM operations
	public static void showMenu(Scanner scanner) {
		while (true) {
			System.out.println("\n----- ATM Menu -----");
			System.out.println("1. Withdraw");
			System.out.println("2. Deposit");
			System.out.println("3. Check Balance");
			System.out.println("4. Exit");
			System.out.print("Choose an option: ");

			int choice = scanner.nextInt();
			try {
				switch (choice) {
				case 1:
					withdraw(scanner);
					break;
				case 2:
					deposit(scanner);
					break;
				case 3:
					System.out.println("Current Balance: ₹" + balance);
			 		break;
				case 4:
					System.out.println("Thank you for using ATM!");
					return;
				default:
					System.out.println("Invalid option. Try again.");
				}
			} catch (InvalidAmountException | InsufficientFundsException e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public static void withdraw(Scanner scanner) throws InvalidAmountException, InsufficientFundsException {
		System.out.print("Enter amount to withdraw: ");
		double amount = scanner.nextDouble();

		if (amount <= 0 || amount % 100 != 0) {
			throw new InvalidAmountException("Amount must be > 0 and in multiples of 100.");
		}
		if (amount > balance) {
			throw new InsufficientFundsException("Insufficient balance.");
		}

		balance -= amount;
		System.out.println("Withdrawal successful. New Balance: ₹" + balance);
	}

	public static void deposit(Scanner scanner) throws InvalidAmountException {
		System.out.print("Enter amount to deposit: ");
		double amount = scanner.nextDouble();

		if (amount <= 0 || amount % 100 != 0) {
			throw new InvalidAmountException("Amount must be > 0 and in multiples of 100.");
		}

		balance += amount;
		System.out.println("Deposit successful. New Balance: ₹" + balance);
	}
}