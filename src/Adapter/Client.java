package Adapter;

public class Client {

	public static void main(String[] args) {
		Shape obj1=new ThirdParty_Rectangle(new RectangleLegacy());
		obj1.draw();

	}

}
