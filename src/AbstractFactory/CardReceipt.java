package AbstractFactory;

public class CardReceipt implements Receipt{

	@Override
	public void generate() {
		System.out.println("Receipt Generated");
		
	}

}
