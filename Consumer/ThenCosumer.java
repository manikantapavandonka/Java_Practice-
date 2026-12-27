package com.Consumer;

import java.util.function.Consumer;

public class ThenCosumer {

	public static void main(String[] args) {
		
		Consumer <String> c1 = i-> System.out.print("Name: "+i +" ");
 		Consumer <String> c2 = i->System.out.println("Length: "+i.length());
 		Consumer <String> c3 = c1.andThen(c2);
 		c3.accept("Srikanth");

	}

}
