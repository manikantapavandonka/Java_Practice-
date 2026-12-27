package com.FileHandling;

import java.io.File;

public class DirectoryCounter {

	public static void main(String[] args) {
		
     File f = new File("Java");
     
     
     if(f.exists()&&f.isDirectory()) {
    	 
    	 File [] files = f.listFiles();
    	 
    	 if(files!=null) {
    		 int fileCount=0;
    		 int directoryCount=0;
    		 for(File file : files) {
    			 if(file.isFile()) {
    				 fileCount++;
    				 System.out.println("File: "+file.getName());
    			 }else if(file.isDirectory()) {
    				 directoryCount++;
    				 System.out.println("Directory: "+file.getName());
    			 }
    	 }
    	  System.out.println("Total Files: "+fileCount);
    	  System.out.println("Total Directories: "+directoryCount);
    		  
     	 }else {
     		 System.out.println("Unable to list directory contents!");
     	 }
     }else{
    	 System.out.println("Directory does not exist!");
     }
     
	}

}
