package day06;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Array06 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		Random random = new Random();
		
		int arr[] = new int[10];
		int sum = 0; 
		int max = arr[0];
		int min = 100;
		
		for(int i=0; i<arr.length; i++) {
			arr[i] = (int)(Math.random()*101);
			sum = sum + arr[i];
			max = Math.max(max, arr[i]);
			min = Math.min(min, arr[i]);		
			
		}
		
		System.out.println(Arrays.toString(arr));
		System.out.println("합계는 " + sum);
		System.out.println("평균값은 " +sum/arr.length);
		System.out.println("최소값은 " + min);
		System.out.println("최대값은 " + max);
		

	}

}
