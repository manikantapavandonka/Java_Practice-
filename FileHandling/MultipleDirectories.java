package com.FileHandling;

import java.io.File;

public class MultipleDirectories {

	public static void main(String[] args) {
		
		File f = new File("Java/Exception Handling");
		if(f.exists()) {
			System.out.println("Directory already exists!");
		}else if(f.mkdirs()){
			System.out.println("Directory created successfully!");
		}else{
			System.out.println("Directory creation failed or already exists!");
		}
		 
		
		if(f.isDirectory()) {
			System.out.println("yes it is a directory!");
		}else {
			System.out.println("no it is not a directory!");
		}
	}

}
