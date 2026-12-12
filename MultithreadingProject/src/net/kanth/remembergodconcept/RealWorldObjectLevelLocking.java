package net.kanth.remembergodconcept;

import java.math.BigDecimal;
import java.util.Map;

interface Bank{
	
	public abstract void deposit(BigDecimal amount,String accountNumberTo,String accountNumberFrom);
	public abstract void withdraw(BigDecimal amount,String accountNumberTo,String accountNumberFrom);
	public abstract BigDecimal getBalance(String accountNumber);
	public abstract void transfer(BigDecimal amount,String accountNumberTo,String accountNumberFrom,Bank bankTo,Bank bankFrom);
	public Map<String, BigDecimal> history =  new java.util.HashMap<String, BigDecimal>();
}

public class RealWorldObjectLevelLocking {
	
	public static void main(String[] args) {
		
		Bank piyushAccount = new HDFCBank();
		piyushAccount.deposit(new BigDecimal(70000), "piyush", "amc");
		
		
		
	}
	
	

}
