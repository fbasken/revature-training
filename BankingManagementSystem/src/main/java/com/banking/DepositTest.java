
package com.banking;

import java.math.BigDecimal;

import com.banking.operations.BankingOperations;

public class DepositTest {

    public static void main(String[] args) {

        BankingOperations operations = new BankingOperations();

        // Replace with your actual account number.
        long accountNumber =  1419231091L;

        BigDecimal depositAmount = new BigDecimal("100.00");

        operations.depositMoney(accountNumber, depositAmount);
    }
}
