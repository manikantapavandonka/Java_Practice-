package com.FileHandling;

import java.io.IOException;

import java.io.File;

import java.io.FileWriter;

public class WritingData {

	public static void main(String[] args) throws IOException{
 			
			FileWriter fw = new FileWriter("Students.txt");
			
			fw.write("rahul, 23, java, rahul123@gmail.com");
			fw.write("narendra, 21, python, naren123@gmail.com");
			fw.write("shiva, 22, mern, shiva123@gmail.com");
			
			fw.close();
			
			System.out.println("Data written successfully!");
		 
		
	}

}
