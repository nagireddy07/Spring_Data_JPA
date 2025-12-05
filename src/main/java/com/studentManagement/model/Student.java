package com.studentManagement.model;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Component
@Scope("prototype")
@Entity
public class Student {
	
	@Id
	private int rollNo;
	private String name;
	private int marks;
	
	public int getrollNo() {
		return rollNo;
	}
	public void setrollNo(int age) {
		this.rollNo = age;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	@Override
	public String toString() {
		return "Student [age=" + rollNo + ", name=" + name + ", marks=" + marks + "]";
	}
		
	
}
