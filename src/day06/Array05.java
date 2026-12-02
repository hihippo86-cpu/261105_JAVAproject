package day06;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Array05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		Random random = new Random();
		
		int[] arr = new int[5];
		int sum =0;
		
		for(int i=0; i<arr.length; i++) {
			arr[i] = (int)(Math.random()*101);
			sum = sum + arr[i];
		}
		
		System.out.println(Arrays.toString(arr));
		System.out.println("총합계:" + sum);
		System.out.println("평균:" + (sum/ (double)arr.length));
		
		scan.close();
		
	}

}
