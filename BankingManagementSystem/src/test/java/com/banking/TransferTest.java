
package com.banking;

import java.math.BigDecimal;
import com.banking.operations.BankingOperations;

public class TransferTest {

    public static void main(String[] args) {

        BankingOperations operations = new BankingOperations();

        long fromAccount = 1419231091L;
        long toAccount = 1738458281L;

        BigDecimal amount = new BigDecimal("50.00");

        operations.transferMoney(fromAccount, toAccount, amount);
    }
}
