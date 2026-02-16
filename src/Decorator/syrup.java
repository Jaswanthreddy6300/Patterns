package Decorator;

public class syrup extends iceCream_Decorator{

	
	public syrup(iceCream ic) {
		super(ic);
	}
	
	public int getCost() {
		return super.getCost()+30;
	}
	
	public String getDescription() {
		return super.getDescription()+" Syrup";
	}

}
