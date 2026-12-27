package com.FileHandling;

import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.io.BufferedWriter;

public class ReadlingFile {

	public static void main(String[] args) {
		
		File f = new File("student.txt");
		
		try {
			
			if(f.createNewFile()) {
				System.out.println("File created successfully");
			}else {
				System.out.println("File already exists");
			}
			
//			file writing
			
			FileWriter fw = new FileWriter(f);
			
			fw.write("My name is lucky");
			
			fw.close();
			
		}catch(IOException e) {
			System.out.println(e.getMessage());
		}
		System.out.println("----------------------------");
		
//		 file reading
		
		try {
			
			FileReader fr = new FileReader(f);
			
			int ch;
			
			while((ch = fr.read()) !=-1) {
				System.out.print((char)ch);
			}
			
			fr.close();
		
		}catch(IOException e) {
			System.out.println(e.getMessage());
		}

	}

}
