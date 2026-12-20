package net.kanth;

import java.math.BigDecimal;

class Account{
	
	private BigDecimal balance;
	private String accountNumber;
	public Account(BigDecimal balance, String accountNumber) {
		super();
		this.balance = balance;
		this.accountNumber = accountNumber;
	}
	
	public synchronized void deposit(BigDecimal amount) {
		System.out.println("Thread " + Thread.currentThread().getName() + " is executing deposit()");
		balance = balance.add(amount);
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {	e.printStackTrace(); } // simulate some delay
	}
	
	public synchronized void withdraw(BigDecimal amount) {
		if(balance.compareTo(amount) < 0) {
			throw new RuntimeException("Insufficient funds");
		}
		balance = balance.subtract(amount);
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {	e.printStackTrace(); } // simulate some delay
		
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public BigDecimal getBalance() {
		return balance;
	}



	
}
public class AccountService {
	/*
	public static void main(String[] args) {
		Account account = new Account(new BigDecimal(1000), "ACC-1");
		
		Thread t1 = new Thread(() -> {
			for(int i=0; i<10; i++) {
				account.deposit(new BigDecimal(100));
			}
		}, "Thread-1");
		
		
		Thread t2 = new Thread(() -> {
			for(int i=0; i<10; i++) {
				account.deposit(new BigDecimal(100));
			}
		}, "Thread-2");
		
		
		t1.start();	
		t2.start();
		
		try {
			t1.join(); 	t2.join();
		} catch (InterruptedException e) { e.printStackTrace();}
		
		System.out.println("Final balance: " + account.getBalance());  
	
		
	}
*/
}
