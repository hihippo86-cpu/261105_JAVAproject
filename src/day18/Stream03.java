package day18;

import java.util.Arrays;

public class Stream03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr [] = {1,2,3,4,5,6,7,8,9,1,2,3};
		//스트림으로 구성하여 중복제거하고, 정렬하여, 짝수만 출력하기
		//중복제거 +쩡렬
		// * -sorted():정렬(오름차순)
		//list.stream().distinct().sorted().forEach(n -> System.out.print(n + " "));
		
		
		Arrays.stream(arr)
		.distinct()
		.sorted()
		.filter(n -> n % 2 == 0)
		.forEach(n -> System.out.print(n + " "));
		
		
		System.out.println();
		//스트림으로 구성하여 중복제거하고, 정렬하여, 홀수만 배열로 출력하기
		
		Arrays.stream(arr)
		.distinct()
		.sorted()
		.filter(n -> n%2 !=0)
		.forEach(n -> System.out.print(n + " "));
	
	
	}

}
