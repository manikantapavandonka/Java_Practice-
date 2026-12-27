package com.Multi_Threading;

class NumberThread extends Thread{
	public void run() {
		for(int i=1; i<=10; i++) {
			System.out.println(i);
		}
	}
}

public class FirstThread {

	public static void main(String[] args) {
           NumberThread nt = new NumberThread();
           
           nt.start();
	}

}
