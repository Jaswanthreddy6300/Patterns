package strategy;

public class StrategyContext {

	Transport t;
	
	public void strategy(Transport t) {
		this.t=t;
		t.deliveryStatus();
	}
}
