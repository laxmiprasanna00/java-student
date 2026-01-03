package com.college.app;

import com.college.model.*;
import com.college.service.*;
import java.util.Scanner;

public class MainApp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student Name : ");
		String name = sc.next();
		
		System.out.println("Enter Age :");
		int age = sc.nextInt();
		
		System.out.println("Enter Contact Number");
		long contactNumber = sc.nextLong();
		 
		System.out.println("Enter Student ID :");
		int studentId = sc.nextInt();
		
		System.out.println("Enter Department : ");
		String department = sc.next();
		
		System.out.println("Enter Course Name : ");
		String courseName = sc.next();
		
		System.out.println("Enter Course Fee : ");
		double courseFee = sc.nextDouble();
		
		
		Person person = new Person(name, age, contactNumber); 
		
		Student std = new Student(studentId, department, courseName);
		std.setName(name);
		std.setAge(age);
		std.setContactNumber(contactNumber);
		
		
		StudentService  service = new StudentService();
		
		System.out.println("***********student details************");
		
		std.studentDetais();
		
		System.out.println("Original Fee : "+courseFee);
		double finalfee = service.calculateDiscountedFee(courseFee,department);
		
		
		System.out.println("Discount Applied : " +(department.equals("IT")?"0.1":"0"));
		System.out.println("Final Fee :" +finalfee);
		
		sc.close();

	}

}
