package com.college.model;

public class Student extends Person{
	public int studentId;
	 public String department;
	 public String courseName;
	public Student() {
		
		
	}
	public Student(int studentId, String department, String courseName) {
		this.studentId = studentId;
		this.department = department;
		this.courseName = courseName;
	}
	public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	 public void studentDetais() {
		System.out.println("Name : " + getName());
		System.out.println("Age : "+ getAge());
		System.out.println("Contact number : "+ getContactNumber());
		System.out.println("Student ID : " +getStudentId());
		System.out.println("Department : "+getDepartment());
		System.out.println("Course : " +getCourseName());
		 
		 
	 }
	
	

}
