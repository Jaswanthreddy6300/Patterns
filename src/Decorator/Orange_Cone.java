package Decorator;

public class Orange_Cone implements iceCream{

	@Override
	public int getCost() {
		return 30;
	}

	@Override
	public String getDescription() {
		return "Orange Cone";
	}

}
