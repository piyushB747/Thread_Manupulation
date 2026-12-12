package net.kanth.claudeoldemo;

import java.math.BigDecimal;

public class TransferService {
	
	public static void transferDeadLock(Account from, Account to, BigDecimal amount) {
		
		 synchronized (from) {
	            synchronized (to) {
	                if (from.withdraw(amount)) {
	                    to.deposit(amount);
	                }
	            }
	        }
	}

	public static void transferAvoidDeadLock(Account from, Account to, BigDecimal amount) {
		
		Account first = from.getAccountNumber().compareTo(to.getAccountNumber()) < 0 ? from : to;
		
        Account second = (first == from) ? to : from;

		synchronized (first) {
			synchronized (second) {
				if (from.withdraw(amount)) {
					to.deposit(amount);
				}
			}
		}
		
	}
	
	public static void main(String[] args) throws InterruptedException {
		   Account a = new Account("ICICI-A", new BigDecimal(1000));
	       Account b = new Account("HDFC-B", new BigDecimal(1000));
	       

	        Thread t1 = new Thread(() -> {
	            for (int i = 0; i < 10; i++) TransferService.transferAvoidDeadLock(a, b, BigDecimal.ONE);
	        });
	        Thread t2 = new Thread(() -> {
	            for (int i = 0; i < 10; i++) TransferService.transferAvoidDeadLock(b, a, BigDecimal.ONE);
	        });
	        

	        t1.start(); t2.start();
	        t1.join();  t2.join();

	        System.out.println("A: " + a.getBalance() + ", B: " + b.getBalance());
	        System.out.println("Total: " + a.getBalance().add(b.getBalance()));   // always 2000
	}
}
