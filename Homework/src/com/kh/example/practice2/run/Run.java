package com.kh.example.practice2.run;

import com.kh.example.practice2.model.vo.Product;

public class Run {
	public static void main(String[] args) {
		Product p = new Product();
		
		String info = p.info();
		System.out.println("===============");
		System.out.println(info);
	}

}
