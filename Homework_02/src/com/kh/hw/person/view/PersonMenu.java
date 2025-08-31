package com.kh.hw.person.view;

import java.util.Scanner;

import com.kh.hw.person.controller.PersonController;
import com.kh.hw.person.model.vo.Person;
import com.kh.hw.person.model.vo.Employee;
import com.kh.hw.person.model.vo.Student;


public class PersonMenu {
	Scanner sc = new Scanner(System.in);
	PersonController pc = new PersonController();
	int count = pc.personCount();
	int ecount = pc.EmployeeCount();
	
	public void mainMenu() {
		
		while (true) {
			System.out.println("학생은 최대 " + pc.SIZE+"명까지 저장할 수 있습니다.");
			System.out.println("현재 저장된 학생은 " + count + "명 입니다.");
			System.out.println("사원은 최대 " + pc.ESIZE + "명까지 저장할 수 있습니다." );
			System.out.println("현재 저장된 사원은 "+ ecount + "명 입니다.");
			System.out.println("=====================");
			System.out.println("메뉴를 선택해주세요");
			System.out.println("1. 학생 메뉴");
			System.out.println("2. 사원 메뉴");
			System.out.println("9. 프로그램종료");
			System.out.println("=====================");
			System.out.print("메뉴선택 : ");
			int menuNo = sc.nextInt();
			sc.nextLine();
			
			switch(menuNo){
				case 1:
					studentMenu();
					break;
				case 2:
					employeeMenu();
					break;
				case 9:
					System.out.println("프로그램을 종료합니다.");
                    return;
			}
		}
			
		}
		
	public void studentMenu() {
		while (true) {
			System.out.println("=====================");
			System.out.println("메뉴를 선택해주세요");
			System.out.println("1. 학생 추가");
			System.out.println("2. 학생 보기");
			System.out.println("9. 메인메뉴로 돌아가기");
			System.out.println("=====================");
			System.out.print("메뉴선택 : ");
			int menuNo = sc.nextInt();
			sc.nextLine();
			
			switch(menuNo){
				case 1:
					insertStudent();
					break;
				case 2:
					printStudent();
					break;
				case 9:
					System.out.println("메인메뉴로 돌아갑니다.");
                    return;
				default:
                	System.out.println("잘못 입력하셨습니다. 다시 입력해주세요.");
			}
		}
		
	}
	public void  employeeMenu() {
		while(true) {
			System.out.println("=====================");
			System.out.println("메뉴를 선택해주세요.");
			System.out.println("1. 사원 추가");
			System.out.println("2. 사원 보기");
			System.out.println("9. 메인으로");
			System.out.println("=====================");
			System.out.println("메뉴선택 : ");
			int menuNo = sc.nextInt();
			sc.nextLine();
			
			switch(menuNo){
			case 1:
				insertEmployee();
				break;
			case 2:
				printEmployee();
				break;
			case 9:
				System.out.println("메인메뉴로 돌아갑니다.");
                return;
			default:
            	System.out.println("잘못 입력하셨습니다. 다시 입력해주세요.");
		}
			
		}
		
	}
	public void insertStudent() {
        System.out.print("학생 이름 : ");
        String name = sc.nextLine();
        
        System.out.print("학생 나이 : ");
        int age = Integer.parseInt(sc.nextLine());
        
        System.out.print("학생 키 : ");
        double height = Double.parseDouble(sc.nextLine());
        
        System.out.print("학생 몸무게 : ");
        double weight = Double.parseDouble(sc.nextLine());
        
        System.out.print("학생 학년 : ");
        int grade = Integer.parseInt(sc.nextLine());
        
        System.out.print("학생 전공 : ");
        String major = sc.nextLine();

        pc.insertStudent(name, age, height, weight, grade, major);
        System.out.println("학생이 추가되었습니다.");
    }
	public void printStudent() {
	    Student[] s = pc.printStudent();
	    for (int i = 0; i < s.length; i++) {
	        if (s[i] != null) {
	            System.out.println(s[i]);
	        }
	    }
	}

	public void insertEmployee() {
        System.out.print("사원 이름 : ");
        String name = sc.nextLine();
        
        System.out.print("사원 나이 : ");
        int age = Integer.parseInt(sc.nextLine());
        
        System.out.print("사원 키 : ");
        double height = Double.parseDouble(sc.nextLine());
        
        System.out.print("사원 몸무게 : ");
        double weight = Double.parseDouble(sc.nextLine());
        
        System.out.print("사원 봉급 : ");
        int salary = Integer.parseInt(sc.nextLine());
        
        System.out.print("사원 부서 : ");
        String dept = sc.nextLine();

        pc.insertStudent(name, age, height, weight, salary, dept);
        System.out.println("사원이 추가되었습니다.");
    }
	public void printEmployee() {
	    Employee[] e = pc.printEmployee();
	    for (int i = 0; i < e.length; i++) {
	        if (e[i] != null) {
	            System.out.println(e[i]);
	        }
	    }
	}


}
