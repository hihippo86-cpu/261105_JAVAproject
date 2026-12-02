package library;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Controller c = new Controller();
		Scanner scan = new Scanner(System.in);

		int menu = 0;
		do {
			System.out.println("--스마트 도서관에 오신걸 환영합니다.--");
			System.out.println("--아래 메뉴를 입력해 주세요.--");
			System.out.println("1.전체도서목록|2.도서검색|3.도서예약");
			System.out.println("4.예약목록|5.도서 등록하기(관리자 모드)");
			System.out.println("0.프로그램 종료");
			System.out.println("선택>");
			menu = scan.nextInt();

			switch (menu) {
			case 1:
				c.printbookList();
				break;
			case 2:
				c.bookSearch();
				break;
			case 3:
				c.bookRent();
				break;
			case 4:
				c.rentList();
				break;
			case 5:
				c.manageBook(scan);
				break;
			case 0:
				System.out.println("종료!");
				break;
			default:
				System.out.println("잘못된 메뉴입니다.!");

			}

		} while (menu != 6);
		scan.close();
	}

}
