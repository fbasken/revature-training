package com.banking.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class SavingsAccount extends Account {

    private BigDecimal minimumBalance;

    public SavingsAccount() {
        super();
    }

    public SavingsAccount(long accountNumber, int customerId,
                          BigDecimal balance, LocalDate createdDate,
                          BigDecimal minimumBalance) {

        super(accountNumber, customerId, "SAVINGS",
              balance, createdDate);

        this.minimumBalance = minimumBalance;
    }

    public BigDecimal getMinimumBalance() {
        return minimumBalance;
    }

    public void setMinimumBalance(BigDecimal minimumBalance) {
        this.minimumBalance = minimumBalance;
    }
}