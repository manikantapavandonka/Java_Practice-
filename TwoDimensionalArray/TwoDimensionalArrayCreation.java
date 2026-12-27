package com.TwoDimensionalArray;

public class TwoDimensionalArrayCreation {

	public static void main(String[] args) {
		int sum = 0;
       int [] [] marks;
       marks = new int[5][5];
//     row one
       marks[0][0]=85;
       marks[0][1]=90;
       marks[0][2]=80;
       marks[0][3]=70;
       marks[0][4]=65;
//     row two
       marks[1][0]=89;
       marks[1][1]=43;
       marks[1][2]=11;
       marks[1][3]=61;
       marks[1][4]=23;
//     row three
       marks[2][0]=25;
       marks[2][1]=39;
       marks[2][2]=53;
       marks[2][3]=76;
       marks[2][4]=81;
//     row four
       marks[3][0]=24;
       marks[3][1]=34;
       marks[3][2]=62;
       marks[3][3]=33;
       marks[3][4]=23;
//     row five
       marks[4][0]=23;
       marks[4][1]=35;
       marks[4][2]=12;
       marks[4][3]=96;
       marks[4][4]=45;
       
       for(int i=0; i<marks.length; i++) {
    	   for(int j=0; j<marks[i].length; j++) {
    		   sum = sum+marks[i][j];
    		   System.out.print(marks[i][j]+" ");
    	   }
    	   System.out.println();
       }
       System.out.println("Sum: "+sum);
	}
}
