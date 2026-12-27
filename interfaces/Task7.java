package com.interfaces;
interface Device{
	void turnOn();
}
interface SmartDevice extends Device{
	void connectWifi();
}
class SmartTv implements SmartDevice{
	@Override
	public void turnOn() {
		System.out.println("Device turned on");
	}
	@Override
	public void connectWifi() {
		System.out.println("WiFi connected");
	}
}
public class Task7 {

	public static void main(String[] args) {
		SmartDevice s;
		s = new SmartTv();
        s.turnOn();
        s.connectWifi();
	}

}
