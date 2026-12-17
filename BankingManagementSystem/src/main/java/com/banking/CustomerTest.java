
package com.banking;

import com.banking.model.Customer;
import com.banking.operations.BankingOperations;

public class CustomerTest {

    public static void main(String[] args) {

        BankingOperations operations = new BankingOperations();

        Customer customer = new Customer(
            0,
            "John Smith",
            "john.smith@example.com",
            "5551234567"
        );

        operations.createCustomer(customer);
    }
}
