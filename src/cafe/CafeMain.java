package cafe;

import java.util.Scanner;

public class CafeMain {
	public static void main(String[] args) {
		/*
		 * 프로그램 설계서 (키오스크) 메뉴명, 가격, 옵션, 옵션가격, 수량 coffee (에스프레소) - 부모클래스 아메리카노 = 에스프레소 +
		 * 물 라떼 = 에스프레소 + 우유 모카 = 에스프레소 + 초콜릿
		 * 
		 * 
		 * 주문을 받아 coffee[] 주문 정보 저장 - 영수증 출력 1.아메리카노(2000원) 2.라떼(3000원) 3.모카(3500원)
		 * 0.주문완료 (영수증 출력)
		 */

		Scanner scan = new Scanner(System.in);
		System.out.println("----------Cafe Menu-----------");
		System.out.println("1.Americano,2500원");
		System.out.println("2.CafeLatte,3000원");
		System.out.println("3.CafeMocha,3500원");
		System.out.println("------------------------------");

		int choice = scan.nextInt();
		if (!(choice == 1 || choice == 2 || choice == 3)) {
			System.out.println("잘못된 입력 입니다.");
		}

		System.out.println("수량을 입력하세요.");
		int count = scan.nextInt();

		if (choice == 1) {
			System.out.println("물 추가 하겠습니까? 1.추가  2.추가 없음");
			int extra = scan.nextInt();
			boolean extraWater = false;
			if (extra == 1) {
				extraWater = true;
			}
			Americano a = new Americano(count, extraWater);

			System.out.println("메뉴 : 아메리카노");
			System.out.println("수량 : " + count);
			System.out.println("옵션 : " + a.getDescription());
			System.out.println("총 가격: " + a.getPrice() + "원");

		} else if (choice == 2) {
			System.out.println("우유 추가 하겠습니까? 1.추가  2.추가 없음");
			int extra = scan.nextInt();
			boolean extraMilk = false;
			if (extra == 1) {
				extraMilk = true;
			}
			Latte l = new Latte(count, extraMilk);

			System.out.println("메뉴 : 카페라떼");
			System.out.println("수량 : " + count);
			System.out.println("옵션 : " + l.getDescription());
			System.out.println("총 가격: " + l.getPrice() + "원");

		} else if (choice == 3) {
			System.out.println("초코 추가 하겠습니까? 1.추가  2.추가 없음");
			int extra = scan.nextInt();
			boolean extraChoco = false;
			if (extra == 1) {
				extraChoco = true;
			}
			Mocha m = new Mocha(count, extraChoco);

			System.out.println("메뉴 : 카페모카");
			System.out.println("수량 : " + count);
			System.out.println("옵션 : " + m.getDescription());
			System.out.println("총 가격: " + m.getPrice() + "원");

		}

	}
}