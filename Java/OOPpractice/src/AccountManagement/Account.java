package AccountManagement;

public class Account {
	
	//Variables
	private String name, department, section, position;
	private int idNumber;
	private double salary, grades;
	
	public Account(String name, String department, String section, String position, int idNumber, double digit){
		this.name = name;
		this.department = department;
		this.section = section;
		this.position = position;
		this.idNumber = idNumber;
		if(position.equalsIgnoreCase("Teacher")) {
			salary = digit;
		}else if(position.equalsIgnoreCase("Student")) {
			grades = digit;
		}
	}
	
	public void setName(String name){
		this.name = name;
	}
	
	public void setDepartment(String department) {
		this.department = department;
	}
	
	public void setSection(String section) {
		this.section = section;
	}
	
	public void setID(int idNumber) {
		this.idNumber = idNumber;
	}
	
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	public void setGrades(double grades) {
		this.grades = grades;
	}
	
	public void setPosition(String position) {
		this.position = position;
	}
	
	public String getName() {
		return name;
	}
	
	public String getDepartment() {
		return department;
	}
	
	public String getSection() {
		return section;
	}
	
	public int getId() {
		return idNumber;
	}
	
	public double getSalary() {
		return salary;
	}
	
	public double getGrades() {
		return grades;
	}
	
	public String getPosition() {
		return position;
	}
	
}
