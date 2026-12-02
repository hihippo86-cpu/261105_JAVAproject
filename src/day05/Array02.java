package day05;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Array02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		Random random = new Random();
		
	//	int arr[] = new int[5];
		
	//	for (int i=0; i<arr.length; i++) {
	//		System.out.println("점수입력");
	//		arr[i] = scan.nextInt();
	//		System.out.println(arr[i]);
	//	}

		
		int arr2 [] = new int [10];
		int sum = 0;
		
		for(int i=0; i<arr2.length; i++) {
			arr2[i] = (int)(Math.random()*101); //0뒤에 안쓰면 기본으로 0부터 시작됨
			sum += arr2[i];
		}
		System.out.println(Arrays.toString(arr2));
		System.out.println("총합계:" + sum);
		System.out.println("평균:" + (sum/ (double)arr2.length));
		
		scan.close();
	}

}



//1~10 랜덤숫자
//int random1 = (int)(Math.random()*10)+1;
//System.out.println(random1);