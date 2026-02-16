package Prototype;

public class intelligentStudent extends Student{

	int iq;
	public int getIq() {
		return iq;
	}


	public void setIq(int iq) {
		this.iq = iq;
	}


	public intelligentStudent(intelligentStudent student) {
		super(student);
		this.iq=student.iq;
	}
	
	
	public intelligentStudent() { }
	
	public intelligentStudent clone() {
		return new intelligentStudent(this);
	}
	

}
