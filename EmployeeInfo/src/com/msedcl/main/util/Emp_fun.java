package com.msedcl.main.util;

public class Emp_fun {
	
	@Override
	public String toString() {
		return "Emp_fun [Emp_id=" + Emp_id + ", Emp_name=" + Emp_name + ", dept=" + dept + "]";
	}


	public int  Emp_id=1;
	public String Emp_name="EMPLOYEE1";
	public String dept="IT";
	
	
public Emp_fun() {
	// TODO Auto-generated constructor stub
}


public Emp_fun(int emp_id, String emp_name, String dept) {
	super();
	Emp_id = emp_id;
	Emp_name = emp_name;
	this.dept = dept;
}


public int getEmp_id() {
	return Emp_id;
}


public void setEmp_id(int emp_id) {
	Emp_id = emp_id;
}


public String getEmp_name() {
	return Emp_name;
}


public void setEmp_name(String emp_name) {
	Emp_name = emp_name;
}


public String getDept() {
	return dept;
}


public void setDept(String dept) {
	this.dept = dept;
}

}
