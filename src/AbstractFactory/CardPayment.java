package AbstractFactory;

public class CardPayment implements Payment{

	@Override
	public void pay() {
		System.out.println("CardPayment Done");
	}
	

}
