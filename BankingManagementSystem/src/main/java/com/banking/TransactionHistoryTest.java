
package com.banking;

import com.banking.operations.BankingOperations;

public class TransactionHistoryTest {

    public static void main(String[] args) {

        BankingOperations operations = new BankingOperations();

        // Test the first account.
        long accountNumber = 1738458281L;

        operations.viewTransactionHistory(accountNumber);
    }
}
