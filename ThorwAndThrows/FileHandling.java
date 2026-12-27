package com.ThorwAndThrows;

import java.io.FileReader;
import java.io.IOException;

public class FileHandling {
	
	static void readFile() throws IOException{
		FileReader fr = new FileReader("students.txt");
		fr.close();
	}

	public static void main(String[] args) {
       try {
    	   readFile();
    	   System.out.println("Valid file");
       }catch(IOException e) {
    	   System.out.println("Invalid Number");
       }
	}

}
