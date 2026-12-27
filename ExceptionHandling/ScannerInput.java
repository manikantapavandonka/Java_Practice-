package com.ExceptionHandling;

import java.util.Scanner;
import java.util.InputMismatchException;

public class ScannerInput {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		try {
			System.out.println("Enter the input number: ");
			int num = sc.nextInt();
		}catch(InputMismatchException e) {
			System.out.println("Invalid user input");
		}
		

	}

}
