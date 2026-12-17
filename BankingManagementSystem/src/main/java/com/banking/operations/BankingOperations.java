
package com.banking.operations;

import java.math.BigDecimal;

import com.banking.BankOperations;
import com.banking.model.Account;
import com.banking.model.Customer;
import com.banking.model.AccountType;
import com.banking.model.Transaction;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.banking.database.DBConnection;

import java.sql.Date;
import java.time.LocalDate;

import com.banking.utility.AccountNumberGenerator;

import java.util.UUID;

import java.util.ArrayList;
import java.util.List;

public class BankingOperations implements BankOperations {

	@Override
	public void createCustomer(Customer customer) {

		String sql = "INSERT INTO customers " + "(customer_name, email, phone) " + "VALUES (?, ?, ?)";

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql,
						PreparedStatement.RETURN_GENERATED_KEYS)) {

			statement.setString(1, customer.getCustomerName());
			statement.setString(2, customer.getEmail());
			statement.setString(3, customer.getPhone());

			int rowsInserted = statement.executeUpdate();

			if (rowsInserted > 0) {

				try (ResultSet resultSet = statement.getGeneratedKeys()) {

					if (resultSet.next()) {
						int customerId = resultSet.getInt(1);

						customer.setCustomerId(customerId);

						System.out.println("Customer created successfully!");

						System.out.println("Customer ID: " + customerId);
					}
				}
			}

		} catch (SQLException e) {
			System.out.println("Error creating customer: " + e.getMessage());
		}
	}

	@Override
	public void createAccount(Account account) {

		if (account == null || !AccountType.isValid(account.getAccountType())) {
			System.out.println("Invalid account type.");
			return;
		}

		String sql = "INSERT INTO accounts (account_number, customer_id, account_type, balance, created_date) VALUES (?, ?, ?, ?, ?)";

		int maxAttempts = 5;

		for (int attempt = 1; attempt <= maxAttempts; attempt++) {

			long accountNumber = AccountNumberGenerator.generateAccountNumber();

			try (Connection connection = DBConnection.getConnection();
					PreparedStatement statement = connection.prepareStatement(sql)) {

				statement.setLong(1, accountNumber);
				statement.setInt(2, account.getCustomerId());
				statement.setString(3, account.getAccountType());
				statement.setBigDecimal(4, BigDecimal.ZERO);
				statement.setDate(5, Date.valueOf(LocalDate.now()));

				int rowsInserted = statement.executeUpdate();

				if (rowsInserted > 0) {

					account.setAccountNumber(accountNumber);
					account.setBalance(BigDecimal.ZERO);
					account.setCreatedDate(LocalDate.now());

					System.out.println("Bank account created successfully!");
					System.out.println("Account Number: " + accountNumber);
					System.out.println("Account Type: " + account.getAccountType());
					System.out.printf("Opening Balance: $%,.2f%n", BigDecimal.ZERO);

					return;
				}

			} catch (SQLException e) {

				if (e.getErrorCode() == 1062) {
					System.out.println("Account number collision. Generating another number...");
					continue;
				}

				if (e.getErrorCode() == 1452) {
					System.out.println("Error: Customer ID does not exist. Please create the customer first.");
				} else {
					System.out.println("Error creating account: " + e.getMessage());
				}
				return;
			}
		}

		System.out.println("Unable to generate a unique account number. Please try again.");
	}

	@Override
	public Customer getCustomerDetails(int customerId) {

		String sql = "SELECT * FROM customers WHERE customer_id = ?";

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {

			statement.setInt(1, customerId);

			try (ResultSet resultSet = statement.executeQuery()) {

				if (resultSet.next()) {

					Customer customer = new Customer();

					customer.setCustomerId(resultSet.getInt("customer_id"));

					customer.setCustomerName(resultSet.getString("customer_name"));

					customer.setEmail(resultSet.getString("email"));

					customer.setPhone(resultSet.getString("phone"));

					return customer;
				}
			}

		} catch (SQLException e) {
			System.out.println("Error retrieving customer: " + e.getMessage());
		}

		return null;
	}

	public List<Account> getAccountsByCustomerId(int customerId) {

		String sql = "SELECT * FROM accounts WHERE customer_id = ?";

		List<Account> accounts = new ArrayList<>();

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {

			statement.setInt(1, customerId);

			try (ResultSet resultSet = statement.executeQuery()) {

				while (resultSet.next()) {

					Account account = new Account();

					account.setAccountNumber(resultSet.getLong("account_number"));
					account.setCustomerId(resultSet.getInt("customer_id"));
					account.setAccountType(resultSet.getString("account_type"));
					account.setBalance(resultSet.getBigDecimal("balance"));

					java.sql.Date createdDate = resultSet.getDate("created_date");

					if (createdDate != null) {
						account.setCreatedDate(createdDate.toLocalDate());
					}

					accounts.add(account);
				}
			}

		} catch (SQLException e) {
			System.out.println("Error retrieving customer accounts: " + e.getMessage());
		}

		return accounts;
	}

	@Override
	public void depositMoney(long accountNumber, BigDecimal amount) {

		if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
			System.out.println("Deposit amount must be greater than zero.");
			return;
		}

		String updateSql = "UPDATE accounts SET balance = balance + ? " + "WHERE account_number = ?";

		String insertSql = "INSERT INTO transactions "
				+ "(account_number, transaction_type, amount, transaction_reference) " + "VALUES (?, ?, ?, ?)";

		String reference = UUID.randomUUID().toString();

		try (Connection connection = DBConnection.getConnection()) {

			connection.setAutoCommit(false);

			try {
				int rowsUpdated;

				try (PreparedStatement updateStatement = connection.prepareStatement(updateSql)) {

					updateStatement.setBigDecimal(1, amount);
					updateStatement.setLong(2, accountNumber);

					rowsUpdated = updateStatement.executeUpdate();
				}

				if (rowsUpdated == 0) {
					throw new SQLException("Account not found.");
				}

				try (PreparedStatement insertStatement = connection.prepareStatement(insertSql)) {

					insertStatement.setLong(1, accountNumber);
					insertStatement.setString(2, "DEPOSIT");
					insertStatement.setBigDecimal(3, amount);
					insertStatement.setString(4, reference);

					insertStatement.executeUpdate();
				}

				connection.commit();

				System.out.println("Deposit successful!");
				System.out.printf("Amount deposited: $%,.2f%n", amount);
			} catch (SQLException e) {

				connection.rollback();

				System.out.println("Deposit failed: " + e.getMessage());
			}

		} catch (SQLException e) {
			System.out.println("Database error: " + e.getMessage());
		}
	}

	@Override
	public void withdrawMoney(long accountNumber, BigDecimal amount) {

		if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
			System.out.println("Withdrawal amount must be greater than zero.");
			return;
		}

		String updateSql = "UPDATE accounts SET balance = balance - ? " + "WHERE account_number = ? AND balance >= ?";
		String checkSql = "SELECT account_number FROM accounts WHERE account_number = ?";
		String insertSql = "INSERT INTO transactions "
				+ "(account_number, transaction_type, amount, transaction_reference) " + "VALUES (?, ?, ?, ?)";

		String reference = UUID.randomUUID().toString();

		try (Connection connection = DBConnection.getConnection()) {

			connection.setAutoCommit(false);

			try {
				int rowsUpdated;

				try (PreparedStatement updateStatement = connection.prepareStatement(updateSql)) {

					updateStatement.setBigDecimal(1, amount);
					updateStatement.setLong(2, accountNumber);
					updateStatement.setBigDecimal(3, amount);

					rowsUpdated = updateStatement.executeUpdate();
				}

				if (rowsUpdated == 0) {

					try (PreparedStatement checkStatement = connection.prepareStatement(checkSql)) {

						checkStatement.setLong(1, accountNumber);

						try (ResultSet resultSet = checkStatement.executeQuery()) {

							if (!resultSet.next()) {
								throw new SQLException("Account not found.");
							}

							throw new SQLException("Insufficient balance.");
						}
					}
				}

				try (PreparedStatement insertStatement = connection.prepareStatement(insertSql)) {

					insertStatement.setLong(1, accountNumber);
					insertStatement.setString(2, "WITHDRAWAL");
					insertStatement.setBigDecimal(3, amount);
					insertStatement.setString(4, reference);

					insertStatement.executeUpdate();
				}

				connection.commit();

				System.out.println("Withdrawal successful!");
				System.out.printf("Amount withdrawn: $%,.2f%n", amount);
			} catch (SQLException e) {

				connection.rollback();

				System.out.println("Withdrawal failed: " + e.getMessage());
			}

		} catch (SQLException e) {
			System.out.println("Database error: " + e.getMessage());
		}
	}

	@Override
	public BigDecimal checkAccountBalance(long accountNumber) {

		String sql = "SELECT balance FROM accounts WHERE account_number = ?";

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {

			statement.setLong(1, accountNumber);

			try (ResultSet resultSet = statement.executeQuery()) {

				if (resultSet.next()) {

					BigDecimal balance = resultSet.getBigDecimal("balance");

					System.out.println("Account Number: " + accountNumber);
					System.out.printf("Current Balance: $%,.2f%n", balance);
					return balance;
				}

				System.out.println("Account not found.");
				return null;
			}

		} catch (SQLException e) {

			System.out.println("Database error: " + e.getMessage());
			return null;
		}
	}

	@Override
	public void transferMoney(long fromAccount, long toAccount, BigDecimal amount) {

		if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
			System.out.println("Transfer amount must be greater than zero.");
			return;
		}

		if (fromAccount == toAccount) {
			System.out.println("Cannot transfer money to the same account.");
			return;
		}

		String selectSql = "SELECT account_number, balance FROM accounts " + "WHERE account_number IN (?, ?) "
				+ "ORDER BY account_number FOR UPDATE";

		String updateSql = "UPDATE accounts SET balance = balance - ? " + "WHERE account_number = ? AND balance >= ?";

		String creditSql = "UPDATE accounts SET balance = balance + ? " + "WHERE account_number = ?";

		String insertSql = "INSERT INTO transactions "
				+ "(account_number, transaction_type, amount, transaction_reference) " + "VALUES (?, ?, ?, ?)";

		String reference = UUID.randomUUID().toString();

		try (Connection connection = DBConnection.getConnection()) {

			connection.setAutoCommit(false);

			try {
				BigDecimal fromBalance = null;
				BigDecimal toBalance = null;

				// Lock both accounts in account-number order.
				try (PreparedStatement selectStatement = connection.prepareStatement(selectSql)) {

					selectStatement.setLong(1, fromAccount);
					selectStatement.setLong(2, toAccount);

					try (ResultSet resultSet = selectStatement.executeQuery()) {

						while (resultSet.next()) {

							long accountNumber = resultSet.getLong("account_number");

							BigDecimal balance = resultSet.getBigDecimal("balance");

							if (accountNumber == fromAccount) {
								fromBalance = balance;
							} else if (accountNumber == toAccount) {
								toBalance = balance;
							}
						}
					}
				}

				if (fromBalance == null || toBalance == null) {
					throw new SQLException("One or both accounts were not found.");
				}

				if (fromBalance.compareTo(amount) < 0) {
					throw new SQLException("Insufficient balance.");
				}

				// Deduct money from the sender.
				try (PreparedStatement debitStatement = connection.prepareStatement(updateSql)) {

					debitStatement.setBigDecimal(1, amount);
					debitStatement.setLong(2, fromAccount);
					debitStatement.setBigDecimal(3, amount);

					if (debitStatement.executeUpdate() != 1) {
						throw new SQLException("Unable to debit sender account.");
					}
				}

				// Add money to the receiver.
				try (PreparedStatement creditStatement = connection.prepareStatement(creditSql)) {

					creditStatement.setBigDecimal(1, amount);
					creditStatement.setLong(2, toAccount);

					if (creditStatement.executeUpdate() != 1) {
						throw new SQLException("Unable to credit receiver account.");
					}
				}

				// Record the sender's debit as a negative amount.
				try (PreparedStatement insertStatement = connection.prepareStatement(insertSql)) {

					insertStatement.setLong(1, fromAccount);
					insertStatement.setString(2, "TRANSFER");
					insertStatement.setBigDecimal(3, amount.negate());
					insertStatement.setString(4, reference);

					insertStatement.executeUpdate();
				}

				// Record the receiver's credit as a positive amount.
				try (PreparedStatement insertStatement = connection.prepareStatement(insertSql)) {

					insertStatement.setLong(1, toAccount);
					insertStatement.setString(2, "TRANSFER");
					insertStatement.setBigDecimal(3, amount);
					insertStatement.setString(4, reference);

					insertStatement.executeUpdate();
				}

				connection.commit();

				System.out.println("Transfer successful!");
				System.out.printf("Amount transferred: $%,.2f%n", amount);
				System.out.println("From Account: " + fromAccount);
				System.out.println("To Account: " + toAccount);
				System.out.println("Transaction Reference: " + reference);

			} catch (SQLException e) {

				connection.rollback();

				System.out.println("Transfer failed: " + e.getMessage());
			}

		} catch (SQLException e) {

			System.out.println("Database error: " + e.getMessage());
		}
	}

	public void viewTransactionHistory(long accountNumber) {

		String checkSql = "SELECT account_number FROM accounts WHERE account_number = ?";
		String sql = "SELECT * FROM transactions WHERE account_number = ? ORDER BY transaction_date DESC";

		try (Connection connection = DBConnection.getConnection()) {

			try (PreparedStatement checkStatement = connection.prepareStatement(checkSql)) {

				checkStatement.setLong(1, accountNumber);

				try (ResultSet accountResult = checkStatement.executeQuery()) {

					if (!accountResult.next()) {
						System.out.println("Account not found.");
						return;
					}
				}
			}

			List<Transaction> transactions = new ArrayList<>();

			try (PreparedStatement statement = connection.prepareStatement(sql)) {

				statement.setLong(1, accountNumber);

				try (ResultSet resultSet = statement.executeQuery()) {

					while (resultSet.next()) {

						Transaction transaction = new Transaction(resultSet.getInt("transaction_id"),
								resultSet.getLong("account_number"), resultSet.getString("transaction_type"),
								resultSet.getBigDecimal("amount"), resultSet.getString("transaction_reference"),
								resultSet.getTimestamp("transaction_date").toLocalDateTime());

						transactions.add(transaction);
					}
				}
			}

			System.out.println("========== TRANSACTION HISTORY ==========");
			System.out.println("Account Number: " + accountNumber);

			if (transactions.isEmpty()) {
				System.out.println("No transactions found for this account.");
			} else {

				transactions.forEach(transaction -> {

					System.out.println("-----------------------------------------");
					System.out.println("Transaction ID: " + transaction.getTransactionId());
					System.out.println("Transaction Type: " + transaction.getTransactionType());
					System.out.printf("Amount: $%,.2f%n", transaction.getAmount());
					System.out.println("Reference: " + transaction.getTransactionReference());
					System.out.println("Date: " + transaction.getTransactionDate());
				});
			}

			BigDecimal totalDeposits = transactions.stream().filter(t -> "DEPOSIT".equals(t.getTransactionType()))
					.map(Transaction::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);

			BigDecimal totalWithdrawals = transactions.stream().filter(t -> "WITHDRAWAL".equals(t.getTransactionType()))
					.map(Transaction::getAmount).map(BigDecimal::abs).reduce(BigDecimal.ZERO, BigDecimal::add);

			long transactionCount = transactions.stream().count();

			System.out.println("-----------------------------------------");
			System.out.printf("Total Deposits: $%,.2f%n", totalDeposits);
			System.out.printf("Total Withdrawals: $%,.2f%n", totalWithdrawals);
			System.out.println("Total Transactions: " + transactionCount);

			System.out.println("=========================================");

		} catch (SQLException e) {
			System.out.println("Database error: " + e.getMessage());
		}
	}
}
