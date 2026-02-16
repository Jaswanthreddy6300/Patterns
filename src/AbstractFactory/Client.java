package AbstractFactory;

public class Client {

	public static void main(String[] args) {
		TransactionFacory t1=new CardFactory();
		Payment p1=t1.pay();
		p1.pay();
		Receipt r1=t1.generate();
		r1.generate();
	}

}
