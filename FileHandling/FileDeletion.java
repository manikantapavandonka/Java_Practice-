package com.FileHandling;

import java.io.File;
 
public class FileDeletion {

	public static void main(String[] args)  {
		
		File f = new File("college.txt");
		 
			if(f.exists()) {
				if(f.delete()) {
					System.out.println("FIle deleted successfully!");
				}else {
					System.out.println("File deletion failed");
				}
			}else {
				System.out.println("File does not exist!");
			}
			
		 
	}

}
