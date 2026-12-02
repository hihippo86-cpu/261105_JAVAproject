package day03;

import java.util.Scanner;

public class Exam02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 연도를 숫자로 입력받아 어린이,청소년,어른 으로 구분하기
		// ~13 어린이 , ~19 청소년 , 나머지 성인
		// 어린이 요금 5천원,청소년7천원,성인 만원 입장료 출력
		// ex 2017 입력 - 9살 어린이 입니다. 입장료는 5000원 입니다.
		// 생년월일 유효한 값은 1900~2026년 까지만 유효함 (이외에는 유효하지 않습니다.다시 입력하세요.유효범위는 1900~2026 입니다.
		// 출력)

		Scanner scan = new Scanner(System.in);
		
		int todayYear = 2026;
		int chi = 5000;
		int youth = 7000;
		int adult = 10000;
		int sum =0;

		
		while(true) {
			System.out.println("출생년도를 입력하세요(0은 종료입니다.)");
			int year = scan.nextInt();
			if ( year ==0) {
				break;
			}
		
			int age = todayYear - year;
		
		while (year < 1900 || year > 2026) {
			System.out.println("유효하지 않습니다.");
			System.out.println("다시 입력하세요.유효범위는 1900~2026 입니다.");
			year = scan.nextInt();

		}


		if (age <= 13) {
			System.out.println(age + "살 어린이 입니다.");
			System.out.println("입장료는 5,000원 입니다.");
			sum = sum + chi;
		} else if (age <= 19) {
			System.out.println(age + "살 청소년 입니다.");
			System.out.println("입장료는 7,000원 입니다.");
			sum = sum+youth;
		} else {
			System.out.println(age + "살 성인 입니다.");
			System.out.println("입장료는 10,000원 입니다.");
			sum = sum +adult;
		}
		}
		
		System.out.println("총 입장료는" + sum + "원 입니다.");

		scan.close();

	}

}
