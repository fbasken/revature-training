
package com.banking.operations;

import java.math.BigDecimal;

import com.banking.BankOperations;
import com.banking.model.Account;
import com.banking.model.Customer;

public class BankingOperations implements BankOperations {

	@Override
	public void createCustomer(Customer customer) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void createAccount(Account account) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Customer getCustomerDetails(int customerId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void depositMoney(long accountNumber, BigDecimal amount) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void withdrawMoney(long accountNumber, BigDecimal amount) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public BigDecimal checkAccountBalance(long accountNumber) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void transferMoney(long fromAccount, long toAccount, BigDecimal amount) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void viewTransactionHistory(long accountNumber) {
		// TODO Auto-generated method stub
		
	}

}
