
package com.banking.utility;

import java.security.SecureRandom;

public class AccountNumberGenerator {

	private static final SecureRandom random = new SecureRandom();

	public static long generateAccountNumber() {

		long accountNumber = 1 + random.nextInt(9);

		for (int i = 0; i < 9; i++) {
			accountNumber = accountNumber * 10 + random.nextInt(10);
		}

		return accountNumber;
	}
}
