package com.interfaces;
interface Payment{
	void pay(double amount);
}
class UPIPayment implements Payment{
	@Override
	public void pay(double amount) {
		 System.out.println("Paid using UPI: "+amount);
	}
}
class CardPayment implements Payment{
	@Override
	public void pay(double amount) {
		System.out.println("Paid using Card: "+amount);
	}
}
class CashPayment implements Payment{
	@Override
	public void pay(double amount) {
		System.out.println("Paid using Cash: "+amount);
	}
}
public class Task8 {

	public static void main(String[] args) {
		Payment p;
		p = new UPIPayment();
		p.pay(500.0);
		p = new CardPayment();
		p.pay(1000.0);
		p = new CashPayment();
        p.pay(250.0);
	}

}
