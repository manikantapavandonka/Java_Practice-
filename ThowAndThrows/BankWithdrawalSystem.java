package com.ThowAndThrows;

public class BankWithdrawalSystem {
	
	static void withdraw(double balance, double amount) throws IllegalArgumentException{
		if(amount<=0) {
			throw new IllegalArgumentException("The amount should not be zero or negative");
		}else if(amount>balance) {
			throw new IllegalArgumentException("Withdrawal amount exceeds the balance");
		}else {
			double finalBalance = balance - amount;
			System.out.println("Withdrawal succeeds: "+finalBalance);
		}
	}

	public static void main(String[] args) {
           
		try {
			withdraw(20000.0,30000.0);
		}catch(IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
		
	}

}
