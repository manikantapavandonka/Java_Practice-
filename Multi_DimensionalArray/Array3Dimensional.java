package com.Multi_DimensionalArray;

public class Array3Dimensional {

	public static void main(String[] args) {
		int sum = 0;
      int [][][] marks = {
    		  {{20,30},{50,60},{80,90}},
    		  {{10,20},{60,30},{25,34}}
    		  };
      
      for(int i=0; i<marks.length;i++) {
    	  for(int j=0; j<marks[i].length; j++) {
    		  for(int k=0; k<marks[i][j].length; k++) {
    			  sum=sum+marks[i][j][k];
    			  System.out.print(marks[i][j][k]+ " ");
    		  }
    		  System.out.println();
    	  }
    	  System.out.println();
      }
      System.out.println(sum);
	}

}
