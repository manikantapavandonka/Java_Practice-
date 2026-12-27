package com.TwoDimensionalArray;
import java.util.Scanner;
public class TwoDimensionalInput {

	public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the number of rows: ");
       int rows =sc.nextInt();
       System.out.println("Enter the number of columns: ");
       int columns = sc.nextInt();
       int [][] numbers = new int[rows][columns];
       
       for(int i=0; i<rows; i++) {
    	   for(int j=0; j<columns; j++) {
    		   
    		   System.out.println("Enter element ["+ i +"] ["+ j +"]:");
    		   numbers[i][j]=sc.nextInt();
    	   }
       }
        System.out.println("Array Elements: ");
      
       for(int i=0; i<numbers.length; i++) {
    	   for(int j=0; j<numbers[i].length; j++) {
    		   System.out.print(numbers[i][j] + " ");
    	   }
    	   System.out.println();
       }
       sc.close();
	}

}
