package com.banking.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CurrentAccount extends Account {

    private BigDecimal overdraftLimit;

    public CurrentAccount() {
        super();
    }

    public CurrentAccount(long accountNumber, int customerId,
                          BigDecimal balance, LocalDate createdDate,
                          BigDecimal overdraftLimit) {

        super(accountNumber, customerId, "CURRENT",
              balance, createdDate);

        this.overdraftLimit = overdraftLimit;
    }

    public BigDecimal getOverdraftLimit() {
        return overdraftLimit;
    }

    public void setOverdraftLimit(BigDecimal overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }
}
