package com.kh.example.practice7.model.vo;

public class Employee {
	private int empNo;
	private String empName;
	private String dept;
	private String job;
	private int age;
	private char gender;
	private int salary;
	private double bonusPoint;
	private String phone;
	private String address;
	
	public Employee() {
		
	}
	public Employee(int empNo, String empName) {
		this.empNo = empNo;
		this.empName= empName;
		
	}
	public Employee(int empNo
					, String empName
					, String dept
					, String job
					, int age
					, char gender
					, int salary
					, double bonusPoint
					, String phone
					, String address) {
		
		this.empNo = empNo;
		this.empName = empName;
		this.dept = dept;
		this.job = job;
		this.age = age;
		this.gender = gender;
		this.salary = salary;
		this.bonusPoint = bonusPoint;
		this.phone = phone;
		this.address = address;
		
	}
	
	public int getempNo() {
		return empNo;
	}
	public String getempName() {
		return empName;
	}
	public String getdept() {
		return dept;
	}
	public String getjob() {
		return job;
	}
	public int getage() {
		return age;
	}
	public char getgender() {
		return gender;
	}
	public int getsalary() {
		return salary;
	}
	public double getbonusPoint() {
		return bonusPoint;
	}
	public String getphone() {
		return phone;
	}
	public String getaddress() {
		return address;
	}
	
	
	
	public void setEmpNo(int empNo) {
		this.empNo = empNo;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	public void setJob(String job) {
		this.job = job;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public void setGender(char gender) {
		this.gender = gender;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public void setBonusPoint(double bonusPoint) {
		this.bonusPoint = bonusPoint;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	

}
