package com.interfaces;
interface Camera{
	void takePhoto();
}
interface MusicPlayer{
	void playMusic();
}
interface GPS{
	void navigate();
}
class SmartPhone implements Camera,MusicPlayer,GPS{
	@Override
	public void takePhoto() {
		System.out.println("Photo captured");
	}
	@Override
	public void playMusic() {
		System.out.println("Music playing");
	}
	@Override
	public void navigate() {
		System.out.println("GPS tracking");
	}
}
public class Task6 {

	public static void main(String[] args) {
		SmartPhone s= new SmartPhone();
		Camera c = s;
		MusicPlayer m = s;
		GPS g = s;
		c.takePhoto();
		m.playMusic();
        g.navigate();
	}

}
