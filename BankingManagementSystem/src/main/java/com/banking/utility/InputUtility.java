
package com.banking.utility;

import java.math.BigDecimal;

import java.util.Scanner;
import com.banking.model.AccountType;

public class InputUtility {

	private static final Scanner scanner = new Scanner(System.in);
	
	private static final BigDecimal MAX_MONETARY_AMOUNT =
	        new BigDecimal("9999999999.99");

	public static String getString(String message) {
		System.out.print(message);
		return scanner.nextLine();
	}

	public static int getInt(String message) {
		while (true) {
			System.out.print(message);

			try {
				return Integer.parseInt(scanner.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.println("Invalid input. Please enter a valid integer.");
			}
		}
	}

	public static BigDecimal getBigDecimal(String message) {
		while (true) {
			System.out.print(message);

			try {
				return new BigDecimal(scanner.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.println("Invalid input. Please enter a valid decimal number.");
			}
		}
	}

	public static String getNonEmptyString(String message) {
		while (true) {
			String input = getString(message).trim();

			if (!input.isEmpty()) {
				return input;
			}

			System.out.println("Input cannot be empty. Please try again.");
		}
	}

	public static String getEmail(String message) {
		while (true) {
			String email = getString(message).trim();

			if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
				return email;
			}

			System.out.println("Invalid email address. Please try again.");
		}
	}

	public static String getPhoneNumber(String message) {
		while (true) {
			String phone = getString(message).trim();

			if (phone.matches("^(?:\\+1[- ]?)?(?:[0-9]{3}[- .]?[0-9]{3}[- .]?[0-9]{4}|\\([0-9]{3}\\)[- .]?[0-9]{3}[- .]?[0-9]{4})$")) {
				return phone;
			}

			System.out.println("Invalid phone number. Please try again.");
		}
	}

	public static String getAccountType(String message) {
		while (true) {
			String accountType = getString(message + " (" + AccountType.getAvailableTypes() + "): ").trim()
					.toUpperCase();

			if (AccountType.isValid(accountType)) {
				return accountType;
			}

			System.out.println("Invalid account type. Please try again.");
		}
	}

	public static BigDecimal getPositiveMonetaryAmount(String message) {
		while (true) {
			BigDecimal amount = getBigDecimal(message);

			if (amount.compareTo(BigDecimal.ZERO) <= 0) {
				System.out.println("Amount must be greater than zero. Please try again.");
			} else if (amount.scale() > 2) {
				System.out.println("Amount cannot have more than two decimal places. Please try again.");
			} else if (amount.compareTo(MAX_MONETARY_AMOUNT) > 0) {
				System.out.println("Amount exceeds the maximum allowed value. Please try again.");
			} else {
				return amount;
			}
		}
	}

	public static long getAccountNumber(String message) {
	    while (true) {
	        System.out.print(message);

	        try {
	            long accountNumber = Long.parseLong(scanner.nextLine().trim());

	            if (accountNumber >= 1000000000L && accountNumber <= 9999999999L) {
	                return accountNumber;
	            }

	        } catch (NumberFormatException e) {
	            // Invalid numeric input
	        }

	        System.out.println("Invalid account number. Please enter a 10-digit account number.");
	    }
	}
}
