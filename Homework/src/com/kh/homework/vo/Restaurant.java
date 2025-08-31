package com.kh.homework.vo;

public class Restaurant {
	private String name;
	private String menu;
	private String drink;
	private String desert;
	private int opentime;
	private int num;
	
	
	//getter
	public String getname() {
		return name;
	}
	public String getmenu() {
		return menu;
	}
	public String getdrink() {
		return drink;
	}
	
	public String  getdesert(){
		return desert;
	}
	public int getopentime() {
		return opentime;
	}
	public int getnum() {
		return num;
	}
	
	//setter
	public void setName(String name) {
		this.name = name;	
	}
	
	public void setMenu(String menu) {
		this.menu = menu;
	}
	public void setDrink(String drink) {
		this.drink = drink;
	}
	public void setDesert(String desert) {
		this.desert = desert;
	}
	
	public void setOpentime(int opentime) {
		this.opentime = opentime;
	}
	public void setNum(int num) {
		this.num = num;
	}
	
	//info()
		public String info() {
			String info = "헬스장 이름 : " + name
						+", bmi수치 : " + menu
						+", 어느 운동 : " + drink
						+", 세트간 휴식 시간 : " + desert
						+", 총 운동 시간 : " + opentime;
			return info;
		}
		
	
	
	
	public void open() {
		if(opentime < 9) {
			System.out.println(name +"이(가) 아직 오픈하지않았습니다. 3. Exit을 누른 뒤 다시예약해주세요.");
		}else if(opentime >20) {
			System.out.println(name +"의 영업이 종료되었습니다.");
			
		}else {
			System.out.println(name +"이(가) 영업중입니다. 예약하실 수 있습니다.");
		}
		
	}
	public void reviewOk(){
		System.out.print("리뷰 이벤트로 쐬주 한 병 드립니다!");
	}
	public void reviewNo() {
		System.out.print("리뷰 이벤트 불참 확인하였습니다.");
	}

}
