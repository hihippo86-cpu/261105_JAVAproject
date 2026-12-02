package day17;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class AnonymousClass02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// 리스트 생성
		/*
		 * 1-100까지 랜덤수 10개 저장하는 리스트 만들고 출력
		 * 
		 * 
		 * 
		 */
		Random random = new Random();
		List<Integer> list = new ArrayList<>();
		for (int i = 0; i < 10; i++) {
			int num = random.nextInt(100) + 1;
			list.add(num);
		}
		System.out.println(list);
		
		
		
		Collections.sort(list);
		System.out.println(list);
		
		list.sort(new Comparator<Integer>() {

			@Override
			public int compare(Integer o1, Integer o2) {
				// TODO Auto-generated method stub
				return o2 - o1;
			}
			
		});
		System.out.println(list);
		
		List<String> list2 = new ArrayList<>();
		list2.add("키위");
		list2.add("바나나");
		list2.add("사과");
		list2.add("고양이");
		list2.add("멍멍이");
		System.out.println(list2);
		
		
		list2.sort(new Comparator<String>() {

			@Override
			public int compare(String o1, String o2) {
				// TODO Auto-generated method stub
				return o1.compareTo(o2);
			}
			
		});
		System.out.println(list2);
		
	}
	

}


// 리스트생성
//List<String> list1 = new ArrayList<>();
//list1 = Arrays.asList(arr1);