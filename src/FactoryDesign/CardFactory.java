package FactoryDesign;

public class CardFactory extends PaymentFactory{

	@Override
	public Payment createPayment() {
		return new CardPayment();
	}

}
