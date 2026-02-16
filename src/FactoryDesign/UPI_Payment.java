package FactoryDesign;

public class UPI_Payment implements Payment{

	@Override
	public void pay() {
		System.out.println("UPI Payment");
	}
	

}
