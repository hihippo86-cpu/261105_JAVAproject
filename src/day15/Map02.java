package day15;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Scanner;

public class Map02 {

	public static void main(String[] args) {
		// 과목/점수 저장하는 맵
		// 과목,점수 - 입력받아 맵에 추가
		// 종료 키워드가 나올 때 까지 반복(1=계속 0=종료)
		// 출력,합계,평균 출력

		Map<String, Integer> map = new HashMap<>();
		Scanner scan = new Scanner(System.in);

		while (true) {
			System.out.println("과목을 입력하세요.");
			String subject = scan.next();

			System.out.println("점수를 입력하세요.");
			int score = scan.nextInt();
			map.put(subject, score);

			System.out.print("계속(1) / 종료(0)");
			int num = scan.nextInt();

			if (num == 0) {
				break;
			}

		}

		System.out.println(map);

//    	//출력
//		for (String key : map.keySet()) {
//			System.out.println(key+":" + map.get(key));
		int sum=0;
		
		for (String key : map.keySet()) {
			System.out.println(key + ":" + map.get(key));
			sum += map.get(key);
			
		}
		System.out.println("점수의 합계는 "+ sum+" 점 입니다.");
		
		
		double avg = sum / map.size();
		System.out.println("점수의 평균은 "+avg+" 점 입니다.");
	}

}
