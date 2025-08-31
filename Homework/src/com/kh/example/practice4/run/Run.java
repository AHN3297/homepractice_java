package com.kh.example.practice4.run;

import com.kh.example.practice4.model.vo.Student;

public class Run {

	public static void main(String[] args) {
		Student s = new Student();
		
		String info = s.info();
		System.out.println("===============");
		System.out.println(info);

	}

}
