package library;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import StudentManager.Student;
import word.Word;

public class Controller {
	Scanner scan = new Scanner(System.in);

	private List<Book> bookList = new ArrayList<>();

	public Controller() {

		bookList.add(new Book(1, "자바프로그래밍 입문", "박은종"));
		bookList.add(new Book(2, "풀스택 부트3", "박응용"));
		bookList.add(new Book(3, "웹 표준의 정석", "고경희"));
		bookList.add(new Book(4, "웹 프로그래밍", "송미영"));
		bookList.add(new Book(5, "Node 교과서", "조현영"));
		bookList.add(new Book(6, "플러터 웹 개발", "이정주"));
		bookList.add(new Book(7, "풀스택 중급", "이미영"));
		bookList.add(new Book(8, "소프트웨어 상급", "홍이영"));
		bookList.add(new Book(9, "파이썬 입문", "김미주"));
		bookList.add(new Book(10, "셀레니움 입문", "이나라"));

	}

    //1.도서목록 출력
	public void printbookList() {
		System.out.println("======전체 도서 목록======");
		for (int i = 0; i < bookList.size(); i++) {
			System.out.println(bookList.get(i));
		}
		System.out.println("=======================");
	}

	// 2.도서검색
	public void bookSearch() {
		System.out.println("1. 제목으로 검색  2. 저자로 검색");
		System.out.print("선택 > ");
		int option = scan.nextInt();

		if (option == 1) {
			// 제목으로 검색
			System.out.print("검색할 제목을 입력하세요 > ");
			String title = scan.next();
			for (int i = 0; i < bookList.size(); i++) {
				Book b = bookList.get(i);
				if (b.getTitle().contains(title)) {
					System.out.println(b);
				}
			}
		} else if (option == 2) {
			// 저자로 검색
			System.out.print("검색할 저자를 입력하세요 > ");
			String author = scan.next();
			for (int i = 0; i < bookList.size(); i++) {
				Book b = bookList.get(i);
				if (b.getAuthor().contains(author)) {
					System.out.println(b);
				}
			}
		} else {
			System.out.println("잘못된 선택입니다.");
		}
	}

//3.도서 예약하기
	public void bookRent() {
		System.out.print("예약할 도서 번호:   (도서번호는 전체도서목록 참고)");
		int no = scan.nextInt();
		for (Book b : bookList) {
			if (b.getBookNo() == no) {
				if (b.isAvailable()) {
					System.out.println("예약이 완료 되었습니다. 도서관에 방문하여 픽업 바랍니다.");
					b.setAvailable(false);
					return;

				} else {

					System.out.println("이미 예약된 도서입니다.");
					return;
				}
			}

		}
		System.out.println("존재하지 않는 도서번호입니다.");
	}

//4.예약목록 출력

	public void rentList() {
		System.out.println("======예약도서 목록======");
		for (Book b : bookList) {
			if (!b.isAvailable()) {
				System.out.println(b);
			}
		}

		System.out.println("=======================");
	}

//5.도서 등록하기 (관리자모드)
	public void manageBook(Scanner scan) {
		System.out.println("관리자 모드입니다. 비밀번호를 입력하세요.");
		int pw = scan.nextInt();
		if (pw == 0000) {
			System.out.println("관리자모드를 실행합니다.");

			System.out.println("도서 No.를 입력하세요");
			int bookNo = scan.nextInt();
			System.out.println("도서 이름을 입력하세요");
			String title = scan.next();
			System.out.println("도서 저자를 입력하세요");
			String author = scan.next();

			bookList.add(new Book(bookNo, title, author));

		} else {
			System.out.println("잘못된 접근 입니다.");
		}

	}

}
