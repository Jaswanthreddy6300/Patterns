package Builder_Pattern;

public class student_Model {
	String name;
	int salary;
	String companyName;
	String Role;
	String location;
	private student_Model(Builder builder) {
		this.name=builder.name;
		this.salary=builder.salary;
		this.companyName=builder.companyName;
		this.Role=builder.Role;
		this.location=builder.location;
	}
	public static class Builder{
		String name;
		int salary;
		String companyName;
		String Role;
		String location;
		
		public Builder setName(String name) {
			this.name = name;
			return this;
		}
		public Builder setSalary(int salary) {
			this.salary = salary;
			return this;
		}
		public Builder setCompanyName(String companyName) {
			this.companyName = companyName;
			return this;
		}
		public Builder setRole(String role) {
			Role = role;
			return this;
		}
		public Builder setLocation(String location) {
			this.location = location;
			return this;
		}
		public student_Model build() {
			return new student_Model(this);
		}
		
	}
	public void printDetails() {
		System.out.println("Name: "+name+"\n"+"Role: "+Role+"\n"+"Salary: "+salary+"\n"+"Company: "+companyName+"\n"+"Location: "+location);;
		
	}
}
