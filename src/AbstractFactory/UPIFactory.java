package AbstractFactory;

public class UPIFactory implements TransactionFacory{

	@Override
	public Payment pay() {
		return new UPIPayment();
	}

	@Override
	public Receipt generate() {
		return new UPIReceipt();
	}

}
