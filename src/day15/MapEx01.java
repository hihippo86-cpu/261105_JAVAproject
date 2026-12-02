package day15;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Scanner;

public class MapEx01 implements Word {

	Map<String, String> map = new HashMap<>();

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 맵을 활용한 단어장 프로그램 작성
		// 단어 : 뜻 둘다 스트링 (hello :안녕)
		// 매서드로 분리해서 1. 단어를 등록하는 매서드
		// 2.단어 검색 하는 매서드
		// 3.단어 수정 하는 매서드
		// 4.전체 단어 출력 매서드
		// 5.단어 삭제 매서드
		// 6.종료 매서드

		Scanner scan = new Scanner(System.in);
		MapEx01 m = new MapEx01();
		int menu = 0;

		do {
			System.out.println("--선택--");
			System.out.println("1.단어등록|2.단어검색|3.단어수정");
			System.out.println("4.전체단어출력|5.단어삭제|6.종료");
			System.out.println("선택>");
			menu = scan.nextInt();

			switch (menu) {
			case 1: // 처리메서드 호출
				m.insertWord(scan);
				break;
			case 2: // 처리메서드 호출
				m.searchWord(scan);
				break;
			case 3: // 처리메서드 호출
				m.modifyWord(scan);
				break;
			case 4: // 처리메서드 호출
				m.printWord(scan);
				break;
			case 5: // 처리메서드 호출
				m.removeWord(scan);
				break;
			case 6: // 처리메서드 호출
				System.out.println("종료!");
				break;
			default:
				System.out.println("잘못된 메뉴입니다.!");

			}

		} while (menu != 6);

		scan.close();

	}

	@Override
	public void insertWord(Scanner scan) {
		// TODO Auto-generated method stub

		System.out.println("등록할 단어를 입력하세요.");
		String word = scan.next();

		System.out.println("뜻을 입력하세요.");
		String mean = scan.next();

		map.put(word, mean);
	}

	@Override
//	//containsKey 해당 키가 존재하는지 확인
//	System.out.println(map.containsKey("사과"));
	public void searchWord(Scanner scan) {
		// TODO Auto-generated method stub

		System.out.println("검색할 단어를 입력하세요.");
		String word = scan.next();
		if (map.containsKey(word)) {
			System.out.println(map.get(word));
		} else {
			System.out.println("해당 단어가 없습니다.");
		}

	}

	@Override
	public void modifyWord(Scanner scan) {
		// TODO Auto-generated method stub
		System.out.println("수정할 단어를 입력하세요.");
		String word = scan.next();

		if (map.containsKey(word)) {
			System.out.println("수정할 뜻을 입력하세요.");
			String mean = scan.next();
			map.put(word, mean);

		} else {
			System.out.println("해당 단어가 없습니다.");
		}
	}

	@Override
	public void printWord(Scanner scan) {
		// TODO Auto-generated method stub

		for (String key : map.keySet()) {
			System.out.println(key + ":" + map.get(key));

		}
	}

	@Override
	public void removeWord(Scanner scan) {
		// TODO Auto-generated method stub
		System.out.println("삭제할 단어를 입력하세요.");
		String word = scan.next();
		map.remove(word);
	}

}