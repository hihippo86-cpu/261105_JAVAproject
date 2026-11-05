package day03;

import java.util.Scanner;

public class Dowhile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//한번은 무조건 실행은해. (실행문을 먼저 쓰니까)
		
		//do{실행문;}while(조건식);
		
		Scanner scan = new Scanner(System.in);
		
		char ch;
		
		do {		
			System.out.println("한글자만 입력하세요");
			ch = scan.next().charAt(0);
			System.out.println("입력받은 글자>"+ch);
		} while(ch !='y'); System.out.println("y가 입력되어 종료됩니다."); 
		
		
		scan.close();
		
	}

}
