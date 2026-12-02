package word;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class WordMain {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		// 맵이 아닌 리스트 형식으로
		// 단어 와 뜻 저장
		// 하나의 단어에 뜻이 여러개 저장 될 수 있도록하기
		// 뜻에 띄어쓰기 포함하기
		// 매서드로 분리해서 1. 단어를 등록하는 매서드
		// 2.단어 검색 하는 매서드
		// 3.단어 수정 하는 매서드
		// 4.전체 단어 출력 매서드
		// 5.단어 삭제 매서드
		// 6.파일저장
		//7.종료
		Scanner scan=new Scanner(System.in);
		WordController wc = new WordController();

		int menu = 0;

		do {
			System.out.println("--선택--");
			System.out.println("1.단어등록|2.단어검색|3.단어수정");
			System.out.println("4.전체단어출력|5.단어삭제");
			System.out.println("6.단어내보내기|7.종료");
			System.out.println("선택>");
			menu = scan.nextInt();

			switch (menu) {
			case 1: // 처리메서드 호출
				wc.insertWord(scan);
				break;
			case 2: // 처리메서드 호출
				wc.searchWord(scan);
				break;
			case 3: // 처리메서드 호출
				wc.modifyWord(scan);
				break;
			case 4: // 처리메서드 호출
				wc.printhWord(scan);
				break;
			case 5: // 처리메서드 호출
				wc.deleteWord(scan);
				break;
			case 6:
			    wc.exportWord();
			    break;
			case 7:
			    System.out.println("종료!");
			    break;
			default:
			    System.out.println("잘못된 메뉴입니다.!");
			}
		} while (menu != 7);
		
		scan.close();
		}


	}


