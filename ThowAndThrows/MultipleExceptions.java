package com.ThowAndThrows;

public class MultipleExceptions {
	
	static void calculate(int a, int b) throws ArithmeticException{
		if(b==0) {
			 
			  throw new ArithmeticException("Invalid Number");
		}else {
			int sum = a/b;
			System.out.println(sum);
		}
	}

	public static void main(String[] args) {
          try {
        	  calculate(10,2);
          }catch(ArithmeticException e) {
        	  System.out.println("Cannot be divided by zero");
          }
	}

}
