package Prototype;

public class Client {

	public static void fillRegistry(StudentRegistry registry) {
		Student s1=new Student();
		s1.setAge(22);
		s1.setMarks(90);
		s1.setUniversityName("KL University");
		
		registry.Register("Student1", s1);
		
		intelligentStudent Is1=new intelligentStudent();
		Is1.setIq(276);
		Is1.setAge(36);
		Is1.setMarks(100);
		Is1.setUniversityName("ABC");
		
		registry.Register("IntelligentStudent1", Is1);
		
	}
	
	public static void main(String[] args) {
		StudentRegistry sr=new StudentRegistry();
		
		fillRegistry(sr);
		
		Student s1=sr.get("Student1").clone();
		s1.setName("Jaswanth Reddy");
		
		Student Is1=sr.get("IntelligentStudent1").clone();
		Is1.setName("YoungHoon");
		

	}

}
