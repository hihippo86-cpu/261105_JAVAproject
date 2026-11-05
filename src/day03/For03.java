package day03;

import java.util.Random;
import java.util.Scanner;

public class For03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//구구단 2단 출력
		
		
		Scanner scan = new Scanner(System.in);
		Random random = new Random();
		
		//int dan=2;
		
	//	for(int i =1; i<=9;i++) {
		//	System.out.println("2 x" + i +  "=" + dan*i);
	//	}
	
	
		
		
		
		
		
		System.out.println("숫자를 입력해 주세요");
		int dan= scan.nextInt();
			for(int i =1; i<=9;i++) {
			System.out.println(dan+ "x"  + i +  "=" + dan*i);
		}
	scan.close();
	
	}

	
	
	
}
