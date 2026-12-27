package com.miniprojects;

  class BankAccount{
	  int accountNumber = 10001;
	  String accountHolder = "karthik";
	  double balance = 50000.0;
	  double withdrawAmount;
	  
	  void deposit(int  depositAmount) {
		  if(depositAmount <=0) {
			  System.out.println("Invalid amount");
		  }else{
			  balance = balance + depositAmount;
			  System.out.println("deposited balance :"+balance);
			  System.out.println("Amount deposited successfully");
			  System.out.println("----------------------------------------------");
		  }
	  }
	  void withdraw(int withdrawAmount) {
		  if(withdrawAmount <=0) {
			  System.out.println("Invalid amount");
		  }else if(withdrawAmount > balance){
			  System.out.println("Insufficient Balance");
		  }else {
			  balance = balance - withdrawAmount;
			  System.out.println("Amount withdrawal succesfull");
		  }
	  }
	  void displayBalance() {
		  System.out.println("Current Balance :"+balance);
	  }
  }
  class SavingsAccount extends BankAccount{
	  double interesetRate;
	  void calculateInterest(double interestRate) {
		   double interest = balance*interestRate/100;
		  System.out.println("Interest Rate :"+interest);
	  }
  }
  class PremiumAccount extends SavingsAccount{
	  double cashback;
	  void calculateCashback(double cashbackRate) {
		  cashback = withdrawAmount*cashbackRate/100;
		  System.out.println("cashback :" +cashback);
	  }
  }
public class Banksystem {

	public static void main(String[] args) {
       PremiumAccount user = new PremiumAccount();
       user.deposit(2000);
       user.withdraw(28000);
       user.displayBalance();
       user.calculateInterest(5);
       user.calculateCashback(2);
	}

}
