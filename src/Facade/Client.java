package Facade;

public class Client {
	public static void main(String[] args) {
		OrderFacade oF=new OrderFacade();
		oF.placeOrder();
	}
}
