package Observer;

public class RadioStation implements Observer{
	
	private int temperature;

	@Override
	public void update(int temperature) {
		this.temperature=temperature;
	}
	
	public void display() {
		System.out.println("Radio Station Weather Temperature: "+temperature);
	}

}
