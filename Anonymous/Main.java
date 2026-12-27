package com.Anonymous;
class Vehicle{
	void start() {
		System.out.println("Vehicle starts");
	}
}
public class Main {

	public static void main(String[] args) {
		
		Vehicle v = new Vehicle() {
			void start() {
				System.out.println("car starts");
			}
		};
		Vehicle v1 = new Vehicle() {
			void start() {
				System.out.println("bike starts");
			}
		};
        v.start();
        v1.start();
	}

}
