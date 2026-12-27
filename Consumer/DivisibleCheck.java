package com.Consumer;

import java.util.function.Consumer;

public class DivisibleCheck {

	public static void main(String[] args) {
		
                Consumer <Integer> c = i-> {
			              if(i%3==0) {
				              System.out.println("Divisible by 3");
			                  }else {
				              System.out.println("Not divisible by 3");
			                  }
		                    };
		c.accept(32);

	}

}
