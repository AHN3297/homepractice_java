package com.kh.example.practice6.run;

import com.kh.example.practice6.model.vo.Book;

public class Run {
	public static void main(String[] args) {
		Book b = new Book();
		Book b1 = new Book("책", "동아", "한강");
		Book b2 = new Book("췤췤마잌췤", "꼬레아", "장문복", 1, 3.0);
		
		
		System.out.println("===============");
		System.out.println(b.info());
		
		System.out.println(b1.info());
		
		System.out.println(b2.info());
		
		
	}

}
