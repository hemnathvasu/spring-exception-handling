package com.hemnath.exception;

public class Student {
	private int id;
	private String name;
	private String email;
	private String grade;
	
	public Student(int id, String name, String email, String grade) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.grade = grade;
	}

	public Student() {
		super();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}
	
}
