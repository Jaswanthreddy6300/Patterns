package strategy;

public class Airways implements Transport{

	@Override
	public void deliveryStatus() {
		System.out.println("Courier Delivered Via Airways");
	}
}
