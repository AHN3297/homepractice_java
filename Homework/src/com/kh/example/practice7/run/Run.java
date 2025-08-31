package com.kh.example.practice7.run;

import com.kh.example.practice7.model.vo.Employee;

public class Run {
	public static void main(String[] args) {
		Employee emp = new Employee();
		
		
		emp.setEmpNo(100);
        emp.setEmpName("홍길동");
        emp.setDept("AWS");
        emp.setJob("학생");
        emp.setAge(25);
        emp.setGender('남');
        emp.setSalary(3500000);
        emp.setBonusPoint(0.3);
        emp.setPhone("010-1234-5678");
        emp.setAddress("서울시 홍제동");
    
        System.out.println("사번: " + emp.getempNo());
        System.out.println("이름: " + emp.getempName());
        System.out.println("부서: " + emp.getdept());
        System.out.println("직책: " + emp.getjob());
        System.out.println("나이: " + emp.getage());
        System.out.println("성별: " + emp.getgender());
        System.out.println("급여: " + emp.getsalary());
        System.out.println("보너스율: " + emp.getbonusPoint());
        System.out.println("전화번호: " + emp.getphone());
        System.out.println("주소: " + emp.getaddress());
        
	}
	

}
