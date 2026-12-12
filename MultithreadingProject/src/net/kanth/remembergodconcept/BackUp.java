package net.kanth.remembergodconcept;

/*
import java.math.BigDecimal;
import java.util.Map;

class HDFCBank implements Bank{
	
	private Map<String, BigDecimal> accountBalance = new java.util.HashMap<String, BigDecimal>();
	
	@Override
	public void deposit(BigDecimal amount,String accountNumberTo,String accountNumberFrom) {
		synchronized (accountBalance) {
			BigDecimal balance = accountBalance.get(accountNumberTo);
			if(balance == null){
				balance = new BigDecimal(0);
			}
			balance = balance.add(amount);
			accountBalance.put(accountNumberTo, balance);
		}
	}

	@Override
	public void withdraw(BigDecimal amount,String accountNumberTo,String accountNumberFrom) {
		synchronized (accountBalance) {
			BigDecimal balance = accountBalance.get(accountNumberFrom);
			if(balance == null){
				balance = new BigDecimal(0);
			}
			balance = balance.subtract(amount);
			accountBalance.put(accountNumberFrom, balance);
		}
		
	}

	@Override
	public BigDecimal getBalance(String accountNumber) {
		synchronized (accountBalance) {
			return accountBalance.get(accountNumber);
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
	
}
class ICICIBank implements Bank{
	
	private Map<String, BigDecimal> accountBalance = new java.util.HashMap<String, BigDecimal>();
	
	@Override
	public void deposit(BigDecimal amount,String accountNumberTo,String accountNumberFrom) {
		synchronized (accountBalance) {
			BigDecimal balance = accountBalance.get(accountNumberTo);
			if(balance == null){
				balance = new BigDecimal(0);
			}
			balance = balance.add(amount);
			accountBalance.put(accountNumberTo, balance);
		}
	}

	@Override
	public void withdraw(BigDecimal amount,String accountNumberTo,String accountNumberFrom) {
		synchronized (accountBalance) {
			BigDecimal balance = accountBalance.get(accountNumberFrom);
			if(balance == null){
				balance = new BigDecimal(0);
			}
			balance = balance.subtract(amount);
			accountBalance.put(accountNumberFrom, balance);
		}
		
	}

	@Override
	public BigDecimal getBalance(String accountNumber) {
		synchronized (accountBalance) {
			return accountBalance.get(accountNumber);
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
	
}
class RealWord {

}
*/