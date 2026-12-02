package day06;

import java.util.Arrays;

public class Array07 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String strArr[] = new String[5];
		strArr[0] = "홍길동";
		strArr[1] = "김영이";
		strArr[2] = "고길동";
		strArr[3] = "둘리";
		strArr[4] = "또치";
		
		System.out.println(Arrays.toString(strArr));
		
		
		//strArr 를 2에 넣기
		String strArr2[] = new String[10];
		
		for (int i=0; i<strArr.length; i++) {
			strArr2[i] = strArr[i]; // 받을 상자 먼저 
		}
		System.out.println(Arrays.toString(strArr2));
		System.out.println(Arrays.toString(strArr));
	}

}
