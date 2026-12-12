package net.kanth.remembergodconcept;

import java.math.BigDecimal;
import java.util.Map;

class HDFCBank implements Bank{
	private String accountNumber;
	private BigDecimal balance;
	private String accountHolderName;
	private Map<String, BigDecimal> history = new java.util.HashMap<String, BigDecimal>();
	
	public HDFCBank() {
		super();
	}

	public HDFCBank(String accountNumber, BigDecimal balance) {
		super();
		this.accountNumber = accountNumber;
		this.balance = balance;
	}

	@Override
	public void deposit(BigDecimal amount,String accountNumberTo,String accountNumberFrom) {
		synchronized (history) {
			BigDecimal balance = history.get(accountNumberTo);
			if(balance == null){
				balance = new BigDecimal(0);
			}
			balance = balance.add(amount);
			history.put(accountNumberTo, balance);
		}
	}

	@Override
	public void withdraw(BigDecimal amount,String accountNumberTo,String accountNumberFrom) {
		synchronized (history) {
			BigDecimal balance = history.get(accountNumberFrom);
			if(balance == null){
				balance = new BigDecimal(0);
			}
			balance = balance.subtract(amount);
			history.put(accountNumberFrom, balance);
		}
		
	}

	@Override
	public BigDecimal getBalance(String accountNumber) {
		synchronized (history) {
			return history.get(accountNumber);
		}
		
	}

	@Override
	public void transfer(BigDecimal amount,String accountNumberTo,String accountNumberFrom,Bank bankTo,Bank bankFrom) {
		
		synchronized (bankFrom) {
			bankFrom.withdraw(amount,accountNumberTo,accountNumberFrom);
			
			synchronized (bankTo) {
				bankTo.deposit(amount,accountNumberTo,accountNumberFrom);
			}
			
		}
		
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

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	public String getAccountHolderName() {
		return accountHolderName;
	}

	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}
	
}
class ICICIBank implements Bank{
	private String accountNumber;
	private BigDecimal balance;
	private String accountHolderName;
	private Map<String, BigDecimal> history = new java.util.HashMap<String, BigDecimal>();
	
	@Override
	public void deposit(BigDecimal amount,String accountNumberTo,String accountNumberFrom) {
		synchronized (history) {
			BigDecimal balance = history.get(accountNumberTo);
			if(balance == null){
				balance = new BigDecimal(0);
			}
			balance = balance.add(amount);
			history.put(accountNumberTo, balance);
		}
	}

	@Override
	public void withdraw(BigDecimal amount,String accountNumberTo,String accountNumberFrom) {
		synchronized (history) {
			BigDecimal balance = history.get(accountNumberFrom);
			if(balance == null){
				balance = new BigDecimal(0);
			}
			balance = balance.subtract(amount);
			history.put(accountNumberFrom, balance);
		}
		
	}

	@Override
	public BigDecimal getBalance(String accountNumber) {
		synchronized (history) {
			return history.get(accountNumber);
		}
		
	}

	@Override
	public void transfer(BigDecimal amount,String accountNumberTo,String accountNumberFrom,Bank bankTo,Bank bankFrom) {
		
		synchronized (bankFrom) {
			bankFrom.withdraw(amount,accountNumberTo,accountNumberFrom);
			
			synchronized (bankTo) {
				bankTo.deposit(amount,accountNumberTo,accountNumberFrom);
			}
			
		}
		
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

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	public String getAccountHolderName() {
		return accountHolderName;
	}

	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}

	public ICICIBank() {
		super();
	}

	public ICICIBank(String accountNumber, BigDecimal balance) {
		super();
		this.accountNumber = accountNumber;
		this.balance = balance;
	}
	
	
	
}
class RealWord {

}
