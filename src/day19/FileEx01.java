package day19;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class FileEx01 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		// writer.txt 를 읽어들여 map 에 저장
		// 명단출력, 합계 및 평균 출력
		// 점수가 80점 이상인 학생 명단 출력-> 인원 수 몇명인지 출력

		BufferedReader br = new BufferedReader(new FileReader("writer.txt"));

		Map<String, Integer> map = new HashMap<>();

		while (true) {
			String line = br.readLine();
			if (line == null) {
				break;
			}
			String[] arr = line.split(",");
			map.put(arr[0], Integer.parseInt(arr[1]));

		}
		System.out.println(map);
		br.close();

		int sum = 0;

		for (String key : map.keySet()) {
			System.out.println(key + ":" + map.get(key));
			sum += map.get(key);
		}
		System.out.println("점수의 합계는 " + sum + " 점 입니다.");

		double avg = sum / map.size();
		System.out.println("점수의 평균은 " + avg + " 점 입니다.");
		
		System.out.println("80점 이상 성적우수자");
		int count = 0;
		for(String key : map.keySet()) {
			if(map.get(key) >=80) {
				count++;
				System.out.println(key + ":"+map.get(key));
			}
		}
		System.out.println("성적우수자: "+ count + "명");
	}

}