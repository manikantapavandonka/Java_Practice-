package com.interfaces;
interface Calculator{
	int add(int a, int b);
	int subtract(int a, int b);
}
class BasicCalculator implements Calculator{
	@Override
	public int add(int a , int b) {
		return(a+b);
	}
	@Override
	public int subtract(int a, int b) {
		 return(a-b);
	}
}
public class Task2 {

	public static void main(String[] args) {
      Calculator c;
      c = new BasicCalculator();
      System.out.println("Addition : "+c.add(20,10));
      System.out.println("Subtraction : "+c.subtract(20, 10));
      
	}

}
