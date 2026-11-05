package day02;

import java.util.Random;
import java.util.Scanner;

public class Exam03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//국영수 점수 랜덤으로 생성.(0-100점)
		//각 점수 출력, 합계,평균,패스 출력 
		//패스는 80점이상이면 상, 60점이상이면 중, 나머지는 하
	
		Scanner scan = new Scanner(System.in);
		Random random = new Random();
		

		int kor = (int)(Math.random()*100)+0;
		System.out.println("국어점수는 "+ kor + "점 입니다.");
		
		int eng = (int)(Math.random()*100)+0;
		System.out.println("영어점수는 "+ eng + "점 입니다.");
		
		int math = (int)(Math.random()*100)+0;
		System.out.println("수학점수는 "+ math + "점 입니다.");
		
		int sum = kor+eng+math;	
		System.out.println("세 과목 합계는" + sum + "입니다.");		
		int avg = (kor+eng+math)/3;
		System.out.println("세 과목 평균은" + avg + "입니다.");
		
		if (avg >= 80){
			System.out.println("상");
		}else if (avg >=60 && avg<80) {
			System.out.println("중");
		}else if(avg<60) {System.out.println("하");
		
	}
		
		scan.close();
	} 
}
