package com.jdbc.ATMSimulator;

import java.util.Scanner;

public class ATM {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		AccountsDAO dao = new AccountsDAO();
		TransactionADAO tdao = new TransactionADAO();
		System.out.println("Enter the Account Number");
		int account_no = sc.nextInt();
		System.out.println("Enter the Pin Number");
		String pin = sc.next();

		if (dao.login(account_no, pin)) {
			System.out.println("Login Successful...");
			while (true) {
				System.out.println("1. Balance Enquiry");
				System.out.println("2. Deposit");
				System.out.println("3. Withdrawal");
				System.out.println("4. Transaction");
				System.out.println("5. Exit");

				System.out.println("Select the operation you want to perform");
				int choice = getValidInput();

				switch (choice) {
				case 1: {
					System.out.println("You Entered Balance Enquiry...,");
					System.out.println("\nEnter The Account Number");
					double balance = dao.getBalance(account_no);
					System.err.println("Available Balance: " + balance);
					break;
				}
				case 2: {
					System.out.println("You Entered To Deposit...,");
					System.out.println("Enter The Amount To Deposit");
					double amount = sc.nextDouble();
					boolean flag = dao.deposit(account_no, amount);
					if (flag == true) {
						System.err.println("Depisit Successfull");
					} else {
						System.err.println("Deposit Unsuccessfull, Try again...,");
					}
					break;
				}
				case 3: {
					System.out.println("You Entered To Withdrawal...,");
					System.out.println("Enter The Amount To Withdrawal");
					double amount = sc.nextDouble();
					boolean flag = dao.withdrawal(account_no, amount);
					if (flag == true) {
						System.err.println("Withdrawal Successfull");
					} else {
						System.err.println("Withdrawal Unsuccessfull, Try again...,");
					}
					break;
				}
				case 4 : {
					System.out.println("You Entered To Display Transaction...,");
					System.out.println("Enter how many Transaction to show");
					int n = sc.nextInt();
					tdao.showTransaction(account_no, n);
					break;
				}
				case 5: {
					System.out.println("Exiting, Thank you... See you again");
					sc.close();
					System.exit(0);
					break;
				}
				}
			}
		} else {
			System.out.println("Invalid Credintials, Try Again....,");
		}

	}

	private static int getValidInput() {
		while (!sc.hasNextInt()) {
			System.out.println("Enter the proper choice");
			sc.next();
		}
		return sc.nextInt();
	}
}
