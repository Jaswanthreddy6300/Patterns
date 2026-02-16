package AbstractFactory;

public class UPIReceipt implements Receipt{

	@Override
	public void generate() {
		System.out.println("UPI Receipt Generated");
		
	}

}
