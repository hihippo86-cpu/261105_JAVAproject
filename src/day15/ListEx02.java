package day15;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ListEx02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// 숫자를 스캐너로 입력받아 리스트로 출력
		// 출력 - 전체 합계 출력
		// 47,85,96,45,69,85,63,26,15 엔터 - 이런식으로 스트링으로 받기
		// String -> String[]->list<Integer>

		Scanner scan = new Scanner(System.in);

		System.out.println("숫자를 입력하세요.");
		String str = scan.next();

		// 배열로

		String[] arr = str.split(",");
		List<Integer> list = new ArrayList<>();

		for (String s : arr) {
			list.add(Integer.parseInt(s));

			// 문자를 숫자로 변환 - Integer.parseInt()
//		String num = "123";
//		int num2 = Integer.parseInt(num);
//		System.out.println(num2); //스트링을 인티져로 바꾸기
		}

		System.out.println(list);

		for (int i = 0; i < list.size(); i++) {
			System.out.print(list.get(i));
		}
		System.out.println(); // 이거 한줄 안넣으면 1이 전줄에 가서 붙음.
		int sum = 0;

		for (int i = 0; i < list.size(); i++) {
			sum += list.get(i);

		}
		System.out.println(sum);

	}

}

////리스트 생성
//List<String> list1 = new ArrayList<>();
//향상된- for(int temp : list) {
//sum += temp;
//System.out.println(temp);