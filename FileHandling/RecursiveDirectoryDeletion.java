package com.FileHandling;

import java.io.File;

public class RecursiveDirectoryDeletion {
	
	public static void deleteDirectory(File directory) {
		 File [] files = directory.listFiles();
		 if(files!=null) {
			 
			 for(File file : files) {
				 
				 if(file.isFile()) {
					 
					  if(file.delete()) {
						  System.out.println("File deleted: "+file.getName());
					  }else {
						  System.out.println("File deletion failed: "+file.getName());
					  }
					 
				 } else if(file.isDirectory()) {
					 // Recursive method call
					 deleteDirectory(file);	 
					 
				 }
			 }
			 
		 }else {
			 System.out.println("Unable to list directory content: "+directory.getAbsolutePath());
		 }
		 
		 if(directory.delete()) {
			 System.out.println("Directory deleted: "+directory.getName());
		 }else {
			 System.out.println("Directory deletion failed: "+directory.getName());
		 }
	 }

	
     public static void main(String [] args) {
    	 
    	 File f = new File("Java/Exception Handling/Basic");
    	     	 
    	 if(f.exists() && f.isDirectory()) {
    		 System.out.println("Directory exists!");
    		 
    		 deleteDirectory(f);
    		 
    		 if(!f.exists()) {
    			 System.out.println("Recursive directory deletion successful!");
    		 }else {
    			 System.out.println("Recursive directory deletion failed!");
    		 }
    	 }else {
    		 System.out.println("Directory does not exists!");
    	 }
	
     }

}
