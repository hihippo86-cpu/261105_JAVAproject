package day12;

import java.util.Scanner;

public class ProductMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);

		// 1.판매할 상품 등록 Product[]
		Product[] menu = new Product[5];

		// 1-2. 배열에 객체 생성 및 등록
		menu[0] = new Product("김밥", 3000);
		menu[1] = new Product("라면", 5000);
		menu[2] = new Product("사이다", 1000);
		menu[3] = new Product("떡볶이", 3000);
		menu[4] = new Product("아메리카노", 2000);

		// .2주문을 담을 Order[] 생성 및 오더 카운트해줄 cnt 생성
		Order[] order = new Order[5];
		int cnt = 0;

		while (true) {

			for (int i = 0; i < menu.length; i++) {
				System.out.println((i + 1) + ". " + menu[i]);
			}

			System.out.println("상품번호를 입력하세요.(0번 입력시 주문이 종료 됩니다.)");
			int num = scan.nextInt();

			if (num == 0) {
				break;
			}

			System.out.println("주문수량을 입력하세요");
			int ea = scan.nextInt();

			order[cnt] = new Order(menu[num - 1].getName(), // 오더 1번인 김밥은 0번 배열에 있으니까 -1 해줘야해.
					ea, menu[num - 1].getPrice());
			cnt++;

			// 3. 주문 배열이 꽉 찼는지 확인.
			if (order.length == cnt) {

				// 3-1. 재배열 생성
				Order[] tmp = new Order[order.length + 3];

				// 3-2. 배열 복사
				System.arraycopy(order, 0, tmp, 0, order.length);

				// 3-3. 배열 주소 변경
				order = tmp;

			}

		}

		// 4.주문 내역 출력
		System.out.println("============영수증==============");

		int total = 0;
		for (int i = 0; i < cnt; i++) {
			total = total + order[i].totalPrice();

			System.out.println(
					"상품명:" + order[i].getName() + "  주문수량:" + order[i].getEa() + " 금액: " + order[i].totalPrice() + "원");
		}
		System.out.println("===========총 지불금액===========");
		System.out.println("총금액: " + total + "원");

		scan.close();
	}

}
