
package com.banking;

import com.banking.operations.BankingOperations;

public class BalanceTest {

    public static void main(String[] args) {

        BankingOperations operations = new BankingOperations();

        // Replace with your actual account number.
        long accountNumber =  1419231091;

        operations.checkAccountBalance(accountNumber);
    }
}
