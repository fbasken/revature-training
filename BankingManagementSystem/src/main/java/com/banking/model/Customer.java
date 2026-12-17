
package com.banking.model;

public class Customer {

    // Instance variables
    private int customerId;
    private String customerName;
    private String email;
    private String phone;

    // Default constructor
    public Customer() {

    }

    // Parameterized constructor
    public Customer(int customerId, String customerName,
                    String email, String phone) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.email = email;
        this.phone = phone;
    }

    // Getters and setters

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
