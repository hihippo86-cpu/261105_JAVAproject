package day02;

import java.util.Random;
import java.util.Scanner;

public class exam02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//정수 2개 랜덤 으로 받기 , 연산자 1개 입력 받기 , 두 정수의 연산결과를 출력, 입력가능한 연산자는 + - * / % 그 외에는 안됨.(연산자 입력은 스트링 혹은 차 )
		
		Scanner scan = new Scanner(System.in);
		Random random = new Random();
		
	// switch사용 
		System.out.println("첫번째 정수를 입력하세요");
		int num1 = scan.nextInt();
		System.out.println("두번째 정수를 입력하세요");
		int num2 = scan.nextInt();
		System.out.println("연산자를 입력하세요");
		String op = scan.next();
		
		switch(op) {
		case"+" : 
			System.out.println(num1 + num2);
			break;
		case"-":
			System.out.println(num1 - num2);
			break;
		case"*":
			System.out.println(num1 * num2);
			break;
		case"/":
			System.out.println(num1 / num2);
			break;
		case"%":
			System.out.println(num1 % num2);
			break;
			default:
				System.out.println("잘못된 연산자 입니다");
		}
						
	// if사용 
		int n1 = (int)(Math.random()*10)+1;
		int n2 = (int)(Math.random()*10)+1;
		System.out.println(n1);
		System.out.println(n2);
		String operators = scan.next();
		System.out.println(operators);
		
		if (operators.equals("+") ) {
			System.out.println(n1+n2);
		} else if (operators.equals("-")) {
				System.out.println(n1-n2);
		} else if (operators.equals("*")) {
				System.out.println(n1*n2);
		} else if (operators.equals("/")) {
				System.out.println(n1/n2);
		} else if (operators.equals("%")) {
			    System.out.println(n1%n2);
		} else {System.out.println("잘못된 연산자 입니다.");
				
			}
	
	}
}

