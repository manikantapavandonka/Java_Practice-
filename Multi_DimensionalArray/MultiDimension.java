package com.Multi_DimensionalArray;

public class MultiDimension {

	public static void main(String[] args) {
    int [][][] marks;
    marks =new int [2][3][3];
//    group one
    marks[0][0][0]=15;               //15 32 22
    marks[0][0][1]=32;               //76 23 46
    marks[0][0][2]=22;               //65 77 31
    marks[0][1][0]=76;
    marks[0][1][1]=23;
    marks[0][1][2]=46;
    marks[0][2][0]=65;
    marks[0][2][1]=77;
    marks[0][2][2]=31;
//   group two
    marks[1][0][0]=21;               //21 98 42
    marks[1][0][1]=98;               //56 36 44
    marks[1][0][2]=42;               //85 27 11
    marks[1][1][0]=56;
    marks[1][1][1]=36;
    marks[1][1][2]=44;
    marks[1][2][0]=85;
    marks[1][2][1]=27;
    marks[1][2][2]=11;
    
    int sum =0;
    for(int i=0; i<marks.length; i++) {
    	for(int j=0; j<marks[i].length; j++) {
    		for(int k=0; k<marks[i][j].length; k++) {
    			sum +=marks[i][j][k];
    			System.out.print(marks[i][j][k]+" ");
    		}
    		System.out.println();
    	}
    	System.out.println();
    }
    System.out.println("Sum: "+sum);
	}

}
