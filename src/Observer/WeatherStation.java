package Observer;
import java.util.*;

public class WeatherStation implements publishers{
	List<Observer> obs=new ArrayList<>();

	@Override
	public void notifyUsers(int temperature) {
		for(Observer o:obs) {
			o.update(temperature);
		}
	}

	@Override
	public void addObserver(Observer o) {
		obs.add(o);
	}

	@Override
	public void removeObserver(Observer o) {
		obs.remove(o);
	}
	

}
