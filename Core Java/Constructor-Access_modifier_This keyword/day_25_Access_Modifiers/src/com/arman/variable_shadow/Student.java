package com.arman.variable_shadow;
//BLC

public class Student {

	private int rollNumber = 101;
	private String studentName = "scott";
	
     public void showStudentData() {
    	 int rollNumber = 999;
    	 String studentName = "Asad";
    	 
    	 
         System.out.println(rollNumber);
         System.out.println(studentName);
	}
}
