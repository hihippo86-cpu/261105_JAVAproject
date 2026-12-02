package day04;

import java.util.Arrays;

public class Array01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		//배열 - new 키워드 필요. 
		//타입 배열명[]; 아직배열객체를 생성하지 않은상태
		//타입[] 배열명; 기본값은 null
		//길이 먼저 정해주기.
		//생선된 배열안의 변수값은 자동으로 초기화가 이루어짐. 숫자타입 은 다 0으로 세팅, 문자타입은 null로~
		
		//int[] arr = new int[5];
		//int[] arr = new int[]{1,2,3,4,5};
		//int[] arr = {1,2,3,4,5};
		//배열의 길이는 0이상.(-허용안됨) , 인덱스는 0부터 시작
		//배열의 총 길이 알고싶을 때는 lenth 쓰기. 마지막 번지는 [lenth -1]
		
	//	int [] arr; //null선언만, 객체는 없음
	//	arr = new int[5]; //선언한 변수에 객체 연결 
	//	int[] arr1 = new int[5]; //만든 5개 배열값은 0으로 초기화
	//	int[] arr2 = new int[] {1,2,3,4,5};
	//	int[] arr3 = {10,20,30,40,50};
		//System.out.println(arr2 [0]);
		
	//	for(int i =0; i<arr2.length;i++) {
	//		System.out.println(arr2[i]);
	//	}
		
		//arr 0번지에 값을 넣고 싶으면 ..
		//
	//	arr[0] = 100;
	//	System.out.println(arr[0]);
	//	arr[1] = 101;
	//	arr[2] = 102;
	//	arr[3] = 103;
	//	arr[4] = 104;
		
		int[] arr4 = new int[10];
		
		for(int i=0; i<arr4.length; i++) {
			arr4[i] = i+100;
			System.out.println(arr4[i]);
		}
		
		
		//Arrays.toString(배열)
		
		System.out.println(Arrays.toString(arr4));
			
	}

}
