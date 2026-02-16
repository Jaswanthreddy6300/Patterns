package strategy;

public class client {

	public static void main(String[] args) {
		StrategyContext sc=new StrategyContext();
		sc.strategy(new RailwayTransport());
	}

}
