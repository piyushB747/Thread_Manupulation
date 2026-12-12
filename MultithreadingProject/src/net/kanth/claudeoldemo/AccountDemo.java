package net.kanth.claudeoldemo;

import java.math.BigDecimal;

class Account {
	private final String accountNumber;
	private BigDecimal balance;

	Account(String accountNumber, BigDecimal balance) {
		this.accountNumber = accountNumber;
		this.balance = balance;
	}

	public synchronized void deposit(BigDecimal amount) {
		System.out.println("Thread  "+Thread.currentThread().getName());
		balance = balance.add(amount);
		try {
			Thread.sleep(8000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} // simulate some delay
	}

	public synchronized boolean withdraw(BigDecimal amount) {
		if (balance.compareTo(amount) < 0) {
			return false; // insufficient funds
		}
		balance = balance.subtract(amount);
		return true;
	}

	public synchronized BigDecimal getBalance() {
		return balance;
	}

	public String getAccountNumber() {
		return accountNumber;
	}
}

public class AccountDemo {
	public static void main(String[] args) throws InterruptedException {

        // Case 1: ONE account shared by two threads -> lock matters
        Account acc = new Account("ACC-1", new BigDecimal(0));

        Thread t1 = new Thread(() -> { for (int i = 0; i < 100; i++) acc.deposit(BigDecimal.ONE); });
        Thread t2 = new Thread(() -> { for (int i = 0; i < 100; i++) acc.deposit(BigDecimal.ONE); });
        t2.start();t1.start();
        t1.join();  t2.join();
        System.out.println("Shared account: " + acc.getBalance());   // always 200000

        // Case 2: TWO accounts, one thread each -> no sharing, no waiting
        Account a = new Account("ACC-A", new BigDecimal(0));
        Account b = new Account("ACC-B", new BigDecimal(0));
        
        Thread t3 = new Thread(() -> { for (int i = 0; i < 100; i++) a.deposit(BigDecimal.ONE); });
        Thread t4 = new Thread(() -> { for (int i = 0; i < 100; i++) b.deposit(BigDecimal.ONE); });
        
       t3.start(); t4.start();
       t3.join();  t4.join();
        
        System.out.println("A: " + a.getBalance() + ", B: " + b.getBalance());   // 100000, 100000

        
	}
}
