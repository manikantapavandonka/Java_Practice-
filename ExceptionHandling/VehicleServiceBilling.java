package com.ExceptionHandling;

import java.util.*;

public class VehicleServiceBilling {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the amount: ");
		String value = sc.nextLine();
		
        try {
        	Double amount = Double.parseDouble(value);
        	if(amount<0) {
        		throw new IllegalArgumentException("Invalid amount");
        	}
        	
        	System.out.println(amount);
        	System.out.println("Service booked succesfully");
        	
        }catch(NumberFormatException e) {
        	System.out.println("Invalid number");
        	
        }catch(IllegalArgumentException e){
        	System.out.println(e.getMessage());
        }
	}
}

