package day18;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Stream;

public class Stream02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		//랜덤수 10개 들어가는 리스트 만들어(1~20)
		Random random = new Random();
		List<Integer> list = new ArrayList<>();
		for (int i = 0; i < 10; i++) {
			int num = random.nextInt(20) + 1;
			list.add(num);
		}
		System.out.println(list);
		
		list.stream().forEach(n -> System.out.print(n+" "));
		System.out.println();
		
		//중복제거
		list.stream().distinct().forEach(n -> System.out.print(n + " "));
		
		System.out.println();
		//중복제거 +쩡렬
		// * -sorted():정렬(오름차순)
		list.stream().distinct().sorted().forEach(n -> System.out.print(n + " "));
		
		// :: 메서드 호출방식
		System.out.println();
		//인티저에서 인트로 바꾸기  ->맵이용
		int sum = list.stream().mapToInt(n -> n.intValue()).sum();
		System.out.println(sum);
		int sum2 = list.stream().mapToInt(Integer::intValue).sum();
		System.out.println(sum2);
		
		
		//스트림 객체 생성 (1회용)
		
		Stream <Integer> stream01 = Stream.of(10,20,30,40,50);
		int total = stream01.mapToInt(Integer::intValue).sum();
		System.out.println(total);
			
	}

}
