
package com.banking;

import com.banking.utility.InputUtility;

import java.math.BigDecimal;

import com.banking.model.Customer;
import com.banking.model.Account;
import com.banking.operations.BankingOperations;

import java.util.List;

public class Main {

	public static void main(String[] args) {

		BankingOperations operations = new BankingOperations();

		int choice = 0;

		do {
			System.out.println("====================================");
			System.out.println("       BANKING MANAGEMENT SYSTEM");
			System.out.println("====================================");

			System.out.println("1. Create Customer");
			System.out.println("2. Create Bank Account");
			System.out.println("3. View Customer Details");
			System.out.println("4. Deposit Money");
			System.out.println("5. Withdraw Money");
			System.out.println("6. Check Account Balance");
			System.out.println("7. Transfer Money");
			System.out.println("8. View Transaction History");
			System.out.println("9. Exit");

			System.out.println();

			choice = InputUtility.getInt("Enter your choice: ");

			switch (choice) {

			case 1:
				System.out.println("\n--- CREATE CUSTOMER ---");

				String customerName = InputUtility.getNonEmptyString("Enter customer name: ");
				String email = InputUtility.getEmail("Enter email: ");
				String phone = InputUtility.getPhoneNumber("Enter phone number: ");

				System.out.println();

				Customer customer = new Customer(0, customerName, email, phone);

				operations.createCustomer(customer);
				break;

			case 2:
				System.out.println("\n--- CREATE BANK ACCOUNT ---");

				int customerId = InputUtility.getInt("Enter customer ID: ");
				String accountType = InputUtility.getAccountType("Enter account type");

				System.out.println();

				Account account = new Account(0L, customerId, accountType, BigDecimal.ZERO, null);

				operations.createAccount(account);
				break;

			case 3:
				System.out.println("\n--- VIEW CUSTOMER DETAILS ---");

				int searchCustomerId = InputUtility.getInt("Enter customer ID: ");

				System.out.println();

				Customer foundCustomer = operations.getCustomerDetails(searchCustomerId);

				if (foundCustomer != null) {

					System.out.println("========== CUSTOMER DETAILS ==========");
					System.out.println("Customer ID: " + foundCustomer.getCustomerId());
					System.out.println("Name: " + foundCustomer.getCustomerName());
					System.out.println("Email: " + foundCustomer.getEmail());
					System.out.println("Phone: " + foundCustomer.getPhone());

					List<Account> accounts = operations.getAccountsByCustomerId(searchCustomerId);

					System.out.println("\n========== ASSOCIATED ACCOUNTS ==========");

					if (accounts.isEmpty()) {
						System.out.println("No bank accounts found for this customer.");
					} else {

						for (Account customerAccount : accounts) {

							System.out.println("-----------------------------------------");
							System.out.println("Account Number: " + customerAccount.getAccountNumber());
							System.out.println("Account Type: " + customerAccount.getAccountType());
							System.out.printf("Balance: $%,.2f%n", customerAccount.getBalance());
							System.out.println("Created Date: " + customerAccount.getCreatedDate());
						}
					}

					System.out.println("=========================================");

				} else {
					System.out.println("Customer not found.");
				}

				break;

			case 4:
				System.out.println("\n--- DEPOSIT MONEY ---");

				long depositAccount = InputUtility.getAccountNumber("Enter account number: ");

				BigDecimal depositAmount = InputUtility.getPositiveMonetaryAmount("Enter deposit amount: ");
				System.out.println();

				operations.depositMoney(depositAccount, depositAmount);
				break;

			case 5:
				System.out.println("\n--- WITHDRAW MONEY ---");

				long withdrawalAccount = InputUtility.getAccountNumber("Enter account number: ");

				BigDecimal withdrawalAmount = InputUtility.getPositiveMonetaryAmount("Enter withdrawal amount: ");

				System.out.println();

				operations.withdrawMoney(withdrawalAccount, withdrawalAmount);
				break;

			case 6:
				System.out.println("\n--- CHECK ACCOUNT BALANCE ---");

				long balanceAccount = InputUtility.getAccountNumber("Enter account number: ");

				System.out.println();

				operations.checkAccountBalance(balanceAccount);
				break;

			case 7:
				System.out.println("\n--- TRANSFER MONEY ---");

				long fromAccount = InputUtility.getAccountNumber("Enter sender account number: ");

				long toAccount = InputUtility.getAccountNumber("Enter receiver account number: ");

				BigDecimal transferAmount = InputUtility.getPositiveMonetaryAmount("Enter transfer amount: ");

				System.out.println();

				operations.transferMoney(fromAccount, toAccount, transferAmount);
				break;

			case 8:
				System.out.println("\n--- VIEW TRANSACTION HISTORY ---");

				long historyAccount = InputUtility.getAccountNumber("Enter account number: ");

				System.out.println();

				operations.viewTransactionHistory(historyAccount);
				break;

			case 9:
				System.out.println("Thank you for using our Banking System!");
				break;

			default:
				System.out.println("Invalid choice. Please try again.");
			}

			System.out.println();

		} while (choice != 9);
	}
}
