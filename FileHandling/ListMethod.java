package com.FileHandling;

import java.io.File;

public class ListMethod {

	public static void main(String[] args) {
		
		File f = new File("Java/Exception Handling");
		
		String [ ] names = f.list();
		
		for(String name: names) {
			System.out.println(name);
		}

	}

}
