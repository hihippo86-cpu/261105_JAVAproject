package day04;

import java.util.Scanner;

public class Exam02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Scanner scan = new Scanner(System.in);
		
		
		int menu=0;
		int total=0;
		int cookie=0;
		int ramen=0;
		int candy=0;
		int gummy=0;
		
		do {
		System.out.println("메뉴 : 1.과자:(2000원) 2.라면:(3000원) 3.사탕(500원) 4.젤리(500원) 5.종료");
		menu = scan.nextInt();
		
		if(menu == 5) {
			System.out.println("종료 합니다.");
			break;
		}
		
		
		switch(menu) {
		case 1:
			System.out.println("과자를 선택하였습니다.2000원");
			cookie ++;
			total = total + 2000;
			break;
		case 2:
			System.out.println("라면을 선택하였습니다.3000원");
			ramen++;
			total = total + 3000;
			break;
		case 3:
			System.out.println("사탕을 선택하였습니다.500원");
			candy++;
			total = total + 500;
			break;
		case 4:
			System.out.println("젤리를 선택하였습니다.500원");
			gummy++;
			total = total +500;
			break;
			default:
		}
		
	}while(true);
		System.out.println("------------bill-------------");
		System.out.println("과자  " + cookie + "    " + cookie*2000);
		System.out.println("라면  " + ramen + "    " + ramen*3000);
		System.out.println("사탕  " + candy + "    " + candy*500);
		System.out.println("젤리  " + gummy + "    " + gummy*500);	
		System.out.println("총 금액은" + total + "원 입니다.");
	}

}