package Builder_Pattern;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		student_Model emp1=new student_Model.Builder()
				.setName("Jaswanth Reddy")
				.setRole("Software Developer")
				.setLocation("Bengaluru")
				.setCompanyName("LTIMindtree")
				.setSalary(30000)
				.build();
		emp1.printDetails();
		
		emp1=new student_Model.Builder().setName("Palle Jaswanth Reddy").build();
		emp1.printDetails();
		
		
	}

}
