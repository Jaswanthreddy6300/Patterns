package Observer;

public class Phone implements Observer{

	private int temperature;
	@Override
	public void update(int temperature) {
		this.temperature=temperature;
	}
	public void display() {
		System.out.println("Weather Temperature: "+temperature);
	}

}
