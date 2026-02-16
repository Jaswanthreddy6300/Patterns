package Proxy;

public class RealImage implements Image{

	@Override
	public void viewImage() {
		loadImage();
	}

	void loadImage() {
		System.out.println("Image Loaded");
	}

}
