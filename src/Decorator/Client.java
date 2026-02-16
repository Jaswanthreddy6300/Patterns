package Decorator;

public class Client {

	public static void main(String[] args) {
		iceCream ic=new Vanilla_Cone();
		System.out.println(ic.getCost());
		ic=new Scoop(ic);
		System.out.println(ic.getCost());
		ic=new syrup(ic);
		System.out.println(ic.getCost());
		System.out.println(ic.getDescription());
	}

}
