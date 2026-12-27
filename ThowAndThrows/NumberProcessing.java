package com.ThowAndThrows;

public class NumberProcessing {
	
	static void processNumber(String name, int divisor) throws ArithmeticException{
		
		
		if(divisor==0) {
			throw new ArithmeticException("Cannot be divided by zero");
		}else{
			try {
				int num = Integer.parseInt(name);
				int cal = num % divisor;
				System.out.println(cal);
			}catch (NumberFormatException e) {
				System.out.println("Invalid number");
			}
		}
	}

	public static void main(String[] args) {
		 
         try {
        	 processNumber("123",0);
         }catch(ArithmeticException e) {
        	 System.out.println(e.getMessage());
         }
		
	}

}
