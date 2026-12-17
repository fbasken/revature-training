
package com.banking;

import com.banking.model.Customer;
import com.banking.operations.BankingOperations;

public class CustomerDetailsTest {

    public static void main(String[] args) {

        BankingOperations operations = new BankingOperations();

        // Use the ID of the customer created earlier.
        int customerId = 1;

        Customer customer =
                operations.getCustomerDetails(customerId);

        if (customer != null) {

            System.out.println("\n--- CUSTOMER DETAILS ---");

            System.out.println(
                "Customer ID: " + customer.getCustomerId()
            );

            System.out.println(
                "Name: " + customer.getCustomerName()
            );

            System.out.println(
                "Email: " + customer.getEmail()
            );

            System.out.println(
                "Phone: " + customer.getPhone()
            );

        } else {
            System.out.println("Customer not found.");
        }
    }
}
