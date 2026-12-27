package com.StringHandling;

public class VowelsCount {
	
	int count = 0;
	  
	static String name = "Education";

	public static void main(String[] args) {
		VowelsCount vc = new VowelsCount();

		for(int i=0; i<name.length(); i++) {
			
			char ch = name.charAt(i);
			  
			if(ch== 'a' || ch=='e' || ch=='i' || ch=='o' ||ch=='u') {
				vc.count++;
			}
			 
		}
		System.out.println(vc.count);
		
	}

}
