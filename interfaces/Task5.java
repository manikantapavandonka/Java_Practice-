package com.interfaces;
interface Vehicle{
	void start();
	void stop();
}
class Car implements Vehicle{
	@Override
	public void start() {
		System.out.println("Car started");
	}
	@Override
	public void stop() {
		System.out.println("Car stopped");
	}
}
class Bike implements Vehicle{
	@Override
	public void start() {
		System.out.println("Bike started");
	}
	@Override
	public void stop() {
		System.out.println("Bike stopped");
	}
}
public class Task5 {

	public static void main(String[] args) {
       Vehicle v1;
       v1 = new Car();
       v1.start();
       v1.stop();
       Vehicle v2;
       v2 = new Bike();
       v2.start();
       v2.stop();
	}

}
