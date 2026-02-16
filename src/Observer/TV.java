package Observer;

public class TV implements Observer{
	
	private int temperature;

	@Override
	public void update(int temperature) {
		this.temperature=temperature;
	}
	
	public void display() {
		System.out.println("TV weather Report Temperature : "+temperature);
	}

}
