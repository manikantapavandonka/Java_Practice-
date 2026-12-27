package com.ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class UserInputIndexFind {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
     
		ArrayList <String> names = new ArrayList<>();
		
		names.add("Sudheep");
		names.add("Pritham");
		names.add("Kiran");
		names.add("Vinay");
		names.add("Prajval");
		
		System.out.println("Enter the index: ");
		System.out.println(names.get(sc.nextInt()));
		 
	}

}
