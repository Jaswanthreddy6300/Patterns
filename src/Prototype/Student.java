package Prototype;

public class Student implements Prototype<Student>{
	String name;
	String universityName;
	int age;
	int marks;
	
	public Student() {}
	
	public Student(Student student) {
		this.name=student.name;
		this.universityName=student.universityName;
		this.age=student.age;
		this.marks=student.marks;
	}
	
	
	
	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public String getUniversityName() {
		return universityName;
	}



	public void setUniversityName(String universityName) {
		this.universityName = universityName;
	}



	public int getAge() {
		return age;
	}



	public void setAge(int age) {
		this.age = age;
	}



	public int getMarks() {
		return marks;
	}



	public void setMarks(int marks) {
		this.marks = marks;
	}



	public Student clone() {
		return new Student(this);
	}
	
}
