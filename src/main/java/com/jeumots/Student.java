package com.jeumots;


import java.util.List;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Student {
	
	
	@Id
	private int rollNo;
	private String sName;
	private int age;
	private int marks;
	private Group groupColor;
	@OneToOne
	private Laptop laptop;
	@OneToMany(mappedBy="student")
	private List<Course> courses;
	
	
	public int getRollNo() {
		return rollNo;
	}
	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}
	public String getsName() {
		return sName;
	}
	public void setsName(String sName) {
		this.sName = sName;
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
	public Group getGroupColor() {
		return groupColor;
	}
	public void setGroupColor(Group groupColor) {
		this.groupColor = groupColor;
	}
	public Laptop getLaptop() {
		return laptop;
	}
	public void setLaptop(Laptop laptop) {
		this.laptop = laptop;
	}
	public List<Course> getCourses() {
		return courses;
	}
	public void setCourses(List<Course> courses) {
		this.courses = courses;
	}
	
	@Override
	public String toString() {
		return "Student [rollNo=" + rollNo + ", sName=" + sName + ", age=" + age + ", marks=" + marks + ", groupColor="
				+ groupColor + ", laptop=" + laptop + ", courses=" + courses + "]";
	}
		
		
	
	
}