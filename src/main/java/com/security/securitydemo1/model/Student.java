package com.security.securitydemo1.model;

public class Student {

	private String name;
	private int id;
	private String technology;

	public Student(String name, int id, String technology) {
		this.name = name;
		this.id = id;
		this.technology = technology;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTechnology() {
		return technology;
	}

	public void setTechnology(String technology) {
		this.technology = technology;
	}
}
