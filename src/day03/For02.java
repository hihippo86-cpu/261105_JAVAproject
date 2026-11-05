package day03;

import java.util.Random;
import java.util.Scanner;

public class For02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//for (1.변수선언;조건식;증감식){실행문;}
		
		 //1-100까지 더하기
		Scanner scan = new Scanner(System.in);
		Random random = new Random();
		
		int sum = 0;
		for(int i = 1; i <= 100; i++){
				sum = sum + i;
		}
		System.out.println(sum);
		//int sum = 0; -- sum은 지역변수 . 반드시 초기화 해줘야해 (local variable)
		
		sum=0;
		for(int i = 1; i <=100; i++) {
			if (i % 2 == 0) {
				sum = sum + i;
			}		
		}
		System.out.println(sum);
	
				
		for(int i =1;i<=5;i++) {
			System.out.println((int)(Math.random()*10)+1);
			}
		

	}
	
}

