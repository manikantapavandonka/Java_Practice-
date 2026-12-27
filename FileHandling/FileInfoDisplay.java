package com.FileHandling;

import java.io.File;
import java.io.IOException;

public class FileInfoDisplay {

	public static void main(String[] args) {
		
		File f = new File("college.txt");
		
		try {
			
			if(f.createNewFile()) {
				
				System.out.println("File created successfully!");
				
			}else {
				
				System.out.println("File already exists!");
			}
			
		}catch(IOException e) {
			
			System.out.println(e.getMessage());
			
		}
		System.out.println(f.exists());
		System.out.println(f.getName());
		System.out.println(f.getPath());
		System.out.println(f.getAbsolutePath());
		System.out.println(f.isFile());
		System.out.println(f.isDirectory());
		System.out.println(f.length());
		System.out.println(f.canRead());
		System.out.println(f.canWrite());
		System.out.println(f.canExecute());
		 
	}

}
