package com.FileHandling;

import java.io.File;

public class ListFilesMethod {

	public static void main(String[] args) {
		
		File f = new File("Java");
		
		File [] files = f.listFiles();
		
		if(files!=null) {
			for(File file: files) {
				
				 System.out.println("Name: " + file.getName());

				 System.out.println("\nAbsolute Path: " + file.getAbsolutePath());

		         System.out.println("\nIs Directory: " + file.isDirectory());

			     System.out.println("\nIs File: " + file.isFile());

		   	     System.out.println("--------------------");
			}
			
		}else {
			System.out.println("Directory does not exist!");
		}

	}

}
