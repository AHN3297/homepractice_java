package com.kh.example.practice2.model.vo;

public class Product {
	private String pName = "반팔";
	private int price = 20000;
	private String brand = "ZARA";
	
	public Product() {
		
	}
	
	public String getpName() {
		return pName;
	}
	public String  getbrand(){
		return brand;
	}
	public int getprice() {
		return price;
	}
	
	public void setPName(String pName) {
		this.pName = pName;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	
	public void setPrice(int price) {
		this.price = price;
	}
	
	public String info() {
		String info = "물건 이름 : " + pName
					+", 가격 : " + price
					+", 브랜드 : " + brand;
					
		return info;
	}

}
