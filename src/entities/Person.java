package entities;

import exeptions.DataExeption;
import exeptions.InfoExeption;

public abstract class Person {
	private int id_Person;
	private String name;
	private int age;
	
	public Person(int id_Person, String name, int age) throws DataExeption, InfoExeption {
		this.id_Person = id_Person;
		
		setName(name);
		setAge(age);
	}
	
	public int getId() {
		return id_Person;
	}

	public String getName() {
		return this.name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public int getAge() {
		return age;
	}
	
	public void setAge(int age) {
		this.age = age;
	}
	
}
