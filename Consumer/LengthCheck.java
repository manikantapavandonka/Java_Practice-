package com.Consumer;

import java.util.function.Consumer;

public class LengthCheck {

	public static void main(String[] args) {
		
		Consumer <String> c = s-> {
			if(s.length()>5) {
			    System.out.println("Long name");
			}else {
				System.out.println("Short name");
			}
		};
		c.accept("Lucky");

	}

}
