package com.college.service;
import com.college.model.*;

public class StudentService extends Student{
	public double calculateDiscountedFee(double courseFee, String department) {
		
		if(department.equals("IT")) {
						
			return courseFee-(courseFee*0.1);
			
		}
			return courseFee;
		}
	}

