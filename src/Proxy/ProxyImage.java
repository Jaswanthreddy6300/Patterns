package Proxy;

public class ProxyImage implements Image{
	RealImage rI;
	
	public void viewImage() {
		if(rI == null) {
			rI=new RealImage();
		}
			rI.loadImage();
	}
}
