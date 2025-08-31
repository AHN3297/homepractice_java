package com.kh.homework.vo;

public class Tree {
	private String name;
	private int water;
	private String plantfood;
	private int pesticide;
	private int howmany;
	private int num;
	
	//getter
		public String getname() {
			return name;
		}
		public int getwater() {
			return water;
		}
		public String getplantfood() {
			return plantfood;
		}
		
		public int  getpesticide(){
			return pesticide;
		}
		public int gethowmany() {
			return howmany;
		}
		public int getnum() {
			return num;
		}
		
		//setter
		public void setName(String name) {
			this.name = name;	
		}
		
		public void setWater(int water) {
			this.water = water;
		}
		public void setPlantfood(String plantfood) {
			this.plantfood = plantfood;
		}
		public void setPesticide(int pesticide) {
			this.pesticide = pesticide;
		}
		
		public void setHowmany(int howmany) {
			this.howmany = howmany;
		}
		public void setNum(int num) {
			this.num = num;
		}
		
		//info()
			public String info() {
				String info = "식물 종류 : " + name
							+", 물 을 안준지 : " + water + "일"
							+", 식물영양제 브랜드 : " + plantfood
							+", 농약을 안준지 : " + pesticide + "일"
							+", 식물 수 : " + howmany;
				return info;
			}

	
	
	public void giveWater(){
		System.out.print("물을 주었습니다!");
	}
	public void givePesticide() {
		System.out.print("농약을 치셨습니다.");
	}
}
