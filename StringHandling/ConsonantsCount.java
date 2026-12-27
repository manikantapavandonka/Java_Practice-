package com.StringHandling;

public class ConsonantsCount {
	
	static int count = 0;
	
	static String name = "Hello Java 123";
	 
	public static void main(String args []) {
		
		for(int i=0; i<name.length(); i++) {
			
			char ch = Character.toLowerCase(name.charAt(i));
			
			if(Character.isLetter(ch)) {
				if(ch!='a' && ch!='e' && ch!='i' && ch!='o' && ch!='u') {
					count++;
				}
			}
		}
		
		System.out.println(count);
		
	}
}
