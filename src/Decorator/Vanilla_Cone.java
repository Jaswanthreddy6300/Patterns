package Decorator;

public class Vanilla_Cone implements iceCream{

	@Override
	public int getCost() {
		return 100;
	}

	@Override
	public String getDescription() {
		return "Vanilla Cone";
	}

}
