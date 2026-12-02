package day05;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Array03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		Random random = new Random();
		
		int arr[] = new int[5];
		int sum=0;
		int i=0;
		
		System.out.println("5명의 점수를 입력하세요.(0-100점)");
		for ( i=0; i<arr.length; i++) {
			arr[i] = scan.nextInt();
			while (arr[i] >100 || arr[i] <0) {
				System.out.println("점수의 범위가 벗어났습니다. 다시 입력하세요.");
				arr[i] = scan.nextInt();
			}
			sum = sum + arr[i];

		}
		
		System.out.println(Arrays.toString(arr));
		System.out.println("합계는 " + sum + "점 입니다.");
		System.out.println("평균은" + (sum/ (double)arr.length) + "점 입니다.");
		


		
		scan.close();
	}

}
