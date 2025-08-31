package com.kh.homework.vo;

public class Soccer {
	private String name;
	private String tim;
	private int member;
	private String color;
	private int time;
	private int num;
	
	//getter
		public String getname() {
			return name;
		}
		public String gettim() {
			return tim;
		}
		public int getmember() {
			return member;
		}
		
		public String  getcolor(){
			return color;
		}
		public int gettime() {
			return time;
		}
		public int getnum() {
			return num;
		}
		
		//setter
		public void setName(String name) {
			this.name = name;	
		}
		
		public void setTim(String tim) {
			this.tim = tim;
		}
		public void setMember(int member) {
			this.member = member;
		}
		public void setColor(String color) {
			this.color = color;
		}
		
		public void setTime(int time) {
			this.time = time;
		}
		public void setNum(int num) {
			this.num = num;
		}
		
		//info()
			public String info() {
				String info = "경기장 이름 : " + name
							+", 팀 이름 : " + tim
							+", 멤버 수 : " + member
							+", 유니폼 색 : " + color
							+", 예약 시각 : " + time;
				return info;
			}
	
	public void succes() {
		System.out.println("예약에 성공하셨습니다!");
		
	}
	

}
