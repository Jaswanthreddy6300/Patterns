package FactoryDesign;

public class client {

	public static void main(String[] args) {
//		Payment p=PaymentFactory.paymentVariations("UPI");
//		p.pay();
		
		PaymentFactory p=new CardFactory();
		p.processPayment();
	}

	
	
}
