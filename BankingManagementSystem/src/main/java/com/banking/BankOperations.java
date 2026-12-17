
package com.banking;

import java.math.BigDecimal;

import com.banking.model.Customer;
import com.banking.model.Account;
import com.banking.model.Transaction;

public interface BankOperations {

    void createCustomer(Customer customer);

    void createAccount(Account account);

    Customer getCustomerDetails(int customerId);

    void depositMoney(long accountNumber, BigDecimal amount);

    void withdrawMoney(long accountNumber, BigDecimal amount);

    BigDecimal checkAccountBalance(long accountNumber);

    void transferMoney(long fromAccount, long toAccount,
                       BigDecimal amount);

    void viewTransactionHistory(long accountNumber);
}
