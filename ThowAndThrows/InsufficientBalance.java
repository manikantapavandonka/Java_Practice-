package com.ThowAndThrows;

class InsufficientBalanceException extends Exception{
	InsufficientBalanceException(String message) {
		super(message);
	}
}

public class InsufficientBalance {
	
	static void withdraw(double balance, double amount)throws InsufficientBalanceException{
		if(amount<=0) {
			throw new IllegalArgumentException("Withdrawal amount must be greater than zero");
		}else if(amount>balance) {
			throw new InsufficientBalanceException("Withdrawal amount exceeds the balance");
		}else {
			double finalBalance = balance - amount;
			System.out.println("Withdrawal Successful: "+finalBalance);
		}
	}

	public static void main(String[] args) {
        try {
        	withdraw(2000.0,0);
        }catch(IllegalArgumentException i) {
        	System.out.println(i.getMessage());
        }catch(InsufficientBalanceException e) {
        	System.out.println(e.getMessage());
        }
		
	}

}
