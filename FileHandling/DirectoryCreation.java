package com.FileHandling;

import java.io.File;

public class DirectoryCreation {

	public static void main(String[] args) {
		
		File f = new File("Java");
		
		if(f.mkdir()) {
			System.out.println("Directory created successfully!");
		}else {
			System.out.println("Directory already exists or failed");
		}
		
		System.out.println(f.isDirectory());
		  

	}

}
