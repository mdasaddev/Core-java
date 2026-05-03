package com.arman.object_properties;

//BLC
public class Manager {

	private int mangerId;
	private String mangerName;
	private double mangerSalary;
	
	public void  setManagerData(int id, String name, double salary) {
		mangerId = id;
		mangerName = name;
		mangerSalary = salary;
	}

	@Override
	public String toString() {
		return "Manager [mangerId=" + mangerId + ", mangerName=" + mangerName + ", mangerSalary=" + mangerSalary + "]";
	}
	
	

}
