package FactoryDesign;

public abstract class PaymentFactory {
	
	
//	//simple Factory but violates the Open closed Principle
//	public static Payment paymentVariations(String type) {
//		if(type.equalsIgnoreCase("Cash")) {
//			return new CashPayment();
//		}
//		else if(type.equalsIgnoreCase("Card")) {
//			return new CardPayment();
//		}
//		else if(type.equalsIgnoreCase("UPI")) {
//			return new UPI_Payment();
//		}
//		else {
//			return null;
//		}
//	}

	public abstract Payment createPayment();
	public void processPayment() {
		Payment p=createPayment();
		p.pay();
	}
	
}
