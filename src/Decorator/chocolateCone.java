package Decorator;

public class chocolateCone implements iceCream{

	@Override
	public int getCost() {
		return 50;
	}

	@Override
	public String getDescription() {
		return "Chocolate Cone";
	}

}
