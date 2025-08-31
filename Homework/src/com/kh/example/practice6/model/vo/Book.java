package com.kh.example.practice6.model.vo;

public class Book {
	private String title;
	private String publisher;
	private String author;
	private int price;
	private double discountRate;
	
	
	public Book() {
		
	}
	public Book(String title , String publisher, String author) {

		this.title = title;
		this.publisher = publisher;
		this.author = author;
	}
	public Book(String title, String publisher, String author, int price, double discountRate) {
		this.title = title;
		this.publisher = publisher;
		this.author = author;
		this.price = price;
		this.discountRate = discountRate;
		
	}
	
	
	public String info() {
		String info = "타이틀 : " + title
					+", 발행자 : " + publisher
					+", 작가 : " + author
					+", 가격 : " + price
					+", 할인율 : " + discountRate;

		return info;
	}
	

}
