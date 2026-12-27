package com.ExceptionHandling;

public class ArrayList {

	public static void main(String[] args) {
		
		String [] names = {"Ravi", "Kiran", "Suresh"};
		
		try {
			System.out.println(names[5]);
		}catch(StringIndexOutOfBoundsException e) {
			System.out.println("Requested Element does not exist");
			System.out.println(e.getMessage());
		}
		

	}

}
