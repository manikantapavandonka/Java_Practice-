package com.FileHandling;

import java.io.File;

import java.io.IOException;

public class SubDirectoryDeletion {

	public static void main(String[] args) {

		File f = new File("Java/Exception Handling/Basic");

		File f1 = new File("Java/Exception Handling/Basic/notes.txt");

		File f2 = new File("Java/Exception Handling/Basic/java.txt");


		if(f.mkdirs()) {

				System.out.println("Directory created successfully!");

		}else if(f.exists()){

				System.out.println("Directory exists!");

		}else {

			System.out.println("Directory creation failed or does not exist!");

		}


		try{

			if(f1.createNewFile()) {

				System.out.println("File created successfully!");

			}else {

				System.out.println("File already exists!");

			}

			System.out.println("-----------------------------------");

		}catch(IOException e) {

			System.out.println(e.getMessage());

		}


		try{

			if(f2.createNewFile()) {

				System.out.println("File created successfully!");

			}else {

				System.out.println("File already exists!");

			}

			System.out.println("-----------------------------------");

		}catch(IOException e) {

			System.out.println(e.getMessage());

		}



		if(f.exists()) {

			if(f.isDirectory()) {

				if(f.delete()) {

					System.out.println("Files deletion successful!");

				}else {

					System.out.println("Files deletion failed");

				}

			}else {

				System.out.println("not a directory!");

			}

		}else {

			System.out.println("Files does not exist!");

		}

	}

}