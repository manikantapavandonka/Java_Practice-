package com.FileHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class AppendingData {

	public static void main(String[] args) throws IOException{
		
		FileWriter fw = new FileWriter("students.txt",true);
		
		fw.write("nikhil, 21, java, nikhil222@gmail.com\n");
		fw.write("manoj, 21, java, manoj222@gmail.com\n");
		fw.write("praveen, 21, python, praveen222@gmail.com\n");
		
		
        fw.close();
        System.out.println("Data written successfully!");
        
        BufferedReader br = new BufferedReader(new FileReader("students.txt"));
        
        String line;
        
        while((line = br.readLine())!= null) {
        	System.out.print((String)line );
        	System.out.println(line);
        }
        
         br.close();
	}

}
