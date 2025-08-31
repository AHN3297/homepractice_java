package com.kh.example.practice4.model.vo;

public class Student {
	private int grade;
	private int classroom;
	private String name;
	private double height;
	private char gender;
	
	public Student() {
		grade = 4;
		classroom = 2;
		name = "KH";
		height = 59.5;
		gender = '남'; 
		
	}
	public int getgrade() {
		return grade;
	}
	public int  getclassroom(){
		return classroom;
	}
	public String name() {
		return name;
	}
	public double height() {
		return height;
	}
	public char gender() {
		return gender;
	}
	
	public void setGrade(int grade) {
		this.grade = grade;
	}
	public void setBrand(int classroom) {
		this.classroom = classroom;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setHeight(double height) {
		this.height = height;
	}
	public void setGender(char gender) {
		this.gender = gender;
	}
	
	public String info() {
		String info = "학년 : " + grade
					+", 반 : " + classroom
					+", 이름 : " + name
					+", 무게 : " + height
					+", 성별 : " + gender;
					
		return info;
	}

	
	

}
