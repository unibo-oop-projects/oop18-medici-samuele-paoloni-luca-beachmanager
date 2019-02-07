package model;

import java.util.Date;

public class Employee {
	
	
	// Dati anagrafici
	private String name;
	private String surname;
	private Date birthday;
	
	public Employee(String name, String surname, Date birthday) {
		this.name = name;
		this.surname = surname;
		this.birthday = birthday;
	}

	
	// Setter e getter 
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSurname() {
		return surname;
	}

	public void setSurname(String surname) {
		this.surname = surname;
	}

	public Date getBirthday() {
		return birthday;
	}

	public void setBirthday(Date birthday) {
		this.birthday = birthday;
	}
	
	
	
	

}
