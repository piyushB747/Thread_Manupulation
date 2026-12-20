package net.kanth;

import java.math.BigDecimal;

public class TransferService {

	public static void transfer(Account from, Account to, BigDecimal amount) {

		Account first = from.getAccountNumber().compareTo(to.getAccountNumber()) < 0 ? from : to;
		Account second = (first == from) ? to : from;

		synchronized (first) {
			synchronized (second) {
				from.withdraw(amount);
				to.deposit(amount);
			}
		}
	}

	public static void main(String[] args) throws InterruptedException {
		Account a = new Account(new BigDecimal(1000), "ACC-1");
		Account b = new Account(new BigDecimal(2000), "ACC-2");

		Thread t1 = new Thread(() -> {
			for (int i = 0; i < 10; i++)
				TransferService.transfer(a, b, BigDecimal.ONE);
		});
		Thread t2 = new Thread(() -> {
			for (int i = 0; i < 10; i++)
				TransferService.transfer(b, a, BigDecimal.ONE);
		});
		
		t1.start();
		t2.start();
		t1.join();
		t2.join();

		System.out.println("A: " + a.getBalance() + ", B: " + b.getBalance());
		System.out.println("Total: " + a.getBalance().add(b.getBalance())); // always 2000
	}

}
