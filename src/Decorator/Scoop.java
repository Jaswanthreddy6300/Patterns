package Decorator;

public class Scoop extends iceCream_Decorator{

	public Scoop(iceCream ic) {
		super(ic);
	}
	
	public int getCost() {
		return super.getCost()+40;
	}
	
	public String getDescription() {
		return super.getDescription()+" Scoop";
	}

}
