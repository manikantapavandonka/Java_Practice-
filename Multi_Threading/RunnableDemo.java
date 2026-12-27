package com.Multi_Threading;

class MyRunnable implements Runnable{
	
	public void run() {
		 System.out.println("Thread is running");
		}
	}


public class RunnableDemo {

	public static void main(String[] args) {
		
		MyRunnable mr = new MyRunnable();
		
		Thread t = new Thread(mr);
		
		t.start();

	}

}
