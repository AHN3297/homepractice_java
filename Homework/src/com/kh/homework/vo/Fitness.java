package com.kh.homework.vo;

public class Fitness {
	private String name;
	private int bmi;
	private String kind;
	private int rest;
	private int totaltime;
	private int menu;
	
	//getter
	public String getname() {
		return name;
	}
	public int getbmi() {
		return bmi;
	}
	public String getkind() {
		return kind;
	}
	
	public int  getrest(){
		return rest;
	}
	public int gettotaltime() {
		return totaltime;
	}
	public int getmenu() {
		return menu;
	}
	
	//setter
	public void setName(String name) {
		this.name = name;	
	}
	
	public void setBmi(int bmi) {
		this.bmi = bmi;
	}
	public void setKind(String kind) {
		this.kind = kind;
	}
	public void setRest(int rest) {
		this.rest = rest;
	}
	
	public void setTotaltime(int totaltime) {
		this.totaltime = totaltime;
	}
	public void setMenu(int menu) {
		this.menu = menu;
	}
	
	//info()
	public String info() {
		String info = "헬스장 이름 : " + name
					+", bmi수치 : " + bmi
					+", 어느 운동 : " + kind
					+", 세트간 휴식 시간 : " + rest
					+", 총 운동 시간 : " + totaltime;
		return info;
	}
	
	
	public void jogging() {
		if(bmi > 25) {
			System.out.println("BMI수치가 비만 수준입니다. 유산소를 선택해주세요");
		}
		
	}
	public void running() {
		System.out.println("유산소 운동을 시작합니다.");
	}
	public void anaerobic() {
		System.out.println("무산소 운동을 시작합니다.");
	}
	

}
