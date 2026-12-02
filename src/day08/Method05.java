package day08;

import java.util.Arrays;

import day07.Exam01;

public class Method05 {

	// 1.배열을 받아 출력하는 매서드.
	public void print(int arr[]) {
		if (arr == null) {
			return;
		}
		for (int num : arr) {
			System.out.print(num + "  ");
		}
		System.out.println(); // 줄바꿈

	}
	// 2.배열을 받아 오름차순 정렬하는 매서드.
	// 접근제어자 (퍼블릭) , 리턴타입 , 메서드 명 (매개변수){

	public void sort(int arr[]) {
		for (int i = 0; i < arr.length - 1; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] > arr[j]) { // > (오름차순) , < (내림차순)
					// 교환
					int t = arr[i];
					arr[i] = arr[j];
					arr[j] = t;
				}
			}
		}

	}

	// 3.최대값 최소값 매서드
	public int max(int arr[]) {
		int max=arr[0];
		for (int i = 0; i < arr.length; i++) {
			max = Math.max(max, arr[i]);

		}
		return max;
	}

	public int min(int arr[]) {
		int min=arr[0];
		for (int i = 0; i < arr.length; i++) {
			min = Math.min(min, arr[i]);
		}
		return min;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[] = { 78, 89, 45, 56 };

//		Method04 m4 = new Method04();
//		m4.print(arr);
//		m4.avg(arr);

		Method05 m5 = new Method05();
		m5.print(arr);
		m5.sort(arr);
		m5.print(arr); // 위에 소트는 되었지만 프린트를 다시 찍어줘야 오름차순 후에 결과값이 나옴
		System.out.println(m5.max(arr));
		System.out.println(m5.min(arr));
		

//		Exam01 e01 = new Exam01();
//		int sum = e01.sum(arr);
//		System.out.println(sum);

	}

}
