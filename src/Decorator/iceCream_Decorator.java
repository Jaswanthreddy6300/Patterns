package Decorator;

public  class iceCream_Decorator implements iceCream{
	
	iceCream ic;
	
	public iceCream_Decorator(iceCream ic) {
		this.ic=ic;
	}

	@Override
	public int getCost() {
		return ic.getCost();
	}

	@Override
	public String getDescription() {
		return ic.getDescription();
	}

}
