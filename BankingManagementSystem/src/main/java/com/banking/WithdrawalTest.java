
package com.banking;

import java.math.BigDecimal;
import com.banking.operations.BankingOperations;

public class WithdrawalTest {

    public static void main(String[] args) {

        BankingOperations operations = new BankingOperations();

        // Replace with your actual account number.
        long accountNumber = 1419231091;

        BigDecimal withdrawalAmount = new BigDecimal("50.00");

        operations.withdrawMoney(accountNumber, withdrawalAmount);
    }
}
