package net.kanth.practice;

import java.math.BigDecimal;

class AccountX {
	private BigDecimal balance;
	private String accountNumber;

	public BigDecimal getBalance() {
		return balance;
	}

	public synchronized void deposit(BigDecimal amount) {
		
		balance = balance.add(amount);
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	
	

}

public class AccountServiceLocking {

}
