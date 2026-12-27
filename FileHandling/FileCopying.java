package com.FileHandling;

import java.io.File;

import java.io.FileInputStream;

import java.io.FileOutputStream;

import java.io.IOException;

public class FileCopying {

	public static void main(String[] args) {
		
		File source = new File("source.txt");
		
		File destination = new File("destination.txt");
		
		if(source.exists() && source.isFile()) {
			
		try(
			FileInputStream fis = new FileInputStream(source);
				
			FileOutputStream fos = new FileOutputStream( destination)
			) {
		
			int data;
			
			while((data = fis.read())!= -1) {
				
				fos.write(data);
				
			}
			
			System.out.println("File copied successfully!");	
				
		}catch(IOException e) {
			
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		
	    }else {
	    	
		    System.out.println("Source file does not exist!");
		    
	    }
		
	}
	
}


