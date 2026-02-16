package Observer;

public class Client {

	public static void main(String[] args) {
		publishers p=new WeatherStation();
		Observer tv=new TV();
		Observer radio=new RadioStation();
		Observer weather=new Phone();
		
		p.addObserver(weather);
		p.addObserver(tv);
		p.addObserver(radio);
		p.notifyUsers(100);
		
		tv.display();
		
	}

}
