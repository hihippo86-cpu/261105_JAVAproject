package day06;

import java.util.Arrays;
import java.util.Random;

public class ArrayEx02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Random random = new Random();

		int arr[] = new int[10];

		for (int i = 0; i < arr.length; i++) {
			arr[i] = (int) (Math.random() * 101);

		}

		System.out.println(Arrays.toString(arr));
		
		for(int i=0; i<arr.length-1; i++) {
			for(int j=i+1; j<arr.length; j++) {
				if(arr[i] > arr[j]) { 					
					int t = arr[i];
					arr[i] = arr[j];
					arr[j] = t;
				}
			}
		}
		System.out.println(Arrays.toString(arr));

	}
}
