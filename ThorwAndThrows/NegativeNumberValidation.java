package com.ThorwAndThrows;

public class NegativeNumberValidation {
	
	static void CheckNumber(int num) {
		if(num<0) {
		throw new IllegalArgumentException("Invalid Number");
		}
	};
 
	public static void main(String[] args) {
		try {
				CheckNumber(21);
				System.out.println("Valid number");
				
		}catch(IllegalArgumentException e) {
			System.out.println("Invalid number");
		}
		

	}

}
