package AbstractFactory;

public class CardFactory implements TransactionFacory{

	@Override
	public Payment pay() {
		return new CardPayment();
	}

	@Override
	public Receipt generate() {
		return new CardReceipt();
	}

}
