package com.interfaces;
interface Bank{
	double INTEREST_RATE = 7.5;
}
class BankDetails implements Bank{
	 
}
public class Task4 {
	
  public static void main(String[]args) {
	  System.out.println("Interest Rate: "+Bank.INTEREST_RATE);
  }
}
