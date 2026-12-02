package day14;

import java.util.ArrayList;
import java.util.Collections;

public class Exam01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// 리스트 생성하여 1-10 까지 반복문 이용하여 추가하고 출력
		// syso 출력 말고 for문으로 돌려서 출력하기

		// 1. 인덱스 4번의 값을 11로 변경 (set이용)
		// 2. 리스트의 1의 값이 있는지 체크하기(t/f) (contains이용)

		// 리스트 생성

		ArrayList<Integer> list = new ArrayList<>();

		// 1-10 까지 반복문 이용하여 추가하고 출력
		// add():요소 추가
		// list.add(100);
		// System.out.println(list);
		// list.add(10);
		// System.out.println(list);
		for (int i = 0; i <= 10; i++) {
			list.add(i);

		}

		// 출력
		// size() ; 리스트의 개수 -> 배열의 랭스와 같은 의미
		// System.out.println(list.size());
		// get(index):인덱스 번지 요소 가져오기
		// System.out.println(list.get(0));
		// System.out.println(list.get(1));
		for (int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i));
		}

		// 인덱스의 4번 값을 11로 변경 (set)
		// set(index,값): 값 변경하기
		// System.out.println(list.set(0, 200));
		// System.out.println(list);

		list.set(4, 11);
		System.out.println(list);

		// 리스트의 1의 값이 있는지 체크하기(t/f) (contains 이용)
		// contains(object) ; 리스트에 이 오브젝이 존재하는지 확인
		// list.add(100);
		// System.out.println(list);
		// System.err.println(list.contains(100));
		System.out.println(list.contains(1));
		
		//indexOf(값) : 해당값의 번지를 리턴 / 없으면 -1
		
		System.out.println(list.indexOf(3));
		
		Collections.sort(list);
		System.out.println(list);

	}

}
