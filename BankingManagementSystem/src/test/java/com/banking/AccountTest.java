
package com.banking;

import java.math.BigDecimal;

import com.banking.model.Account;
import com.banking.operations.BankingOperations;

public class AccountTest {

    public static void main(String[] args) {

        BankingOperations operations = new BankingOperations();

        // Customer ID 1 was created in our previous test.
        int customerId = 1;

        Account account = new Account(
            0,
            customerId,
            "SAVINGS",
            new BigDecimal("500.00"),
            null
        );

        operations.createAccount(account);
    }
}
