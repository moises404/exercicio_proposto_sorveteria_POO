package entities;

import exeptions.DataExeption;
import exeptions.InfoExeption;

public class Employee  extends Person{
	private String role;
	
	public Employee(int id, String name,int age, String role) throws DataExeption, InfoExeption{
		super(id, name, age);
		setRole(role);
	}
	
	public String getRole() {
		return role;
	}
	
	public void setRole(String role) {
		this.role = role;
	}
	
}
