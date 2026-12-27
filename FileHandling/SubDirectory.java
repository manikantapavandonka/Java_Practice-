package com.FileHandling;

import java.io.File;

public class SubDirectory {

	public static void main(String[] args) {
    
		File f = new File("Java/Exception Handling/Basic");
		
		if(f.mkdirs()) {
			System.out.println("Directory created successfully!");
		}else if(f.isDirectory()) {
			System.out.println("Directory already exists!");
		}else {
			System.out.println("Failed to create the directory or already exists!");
		}
		
	}

}
