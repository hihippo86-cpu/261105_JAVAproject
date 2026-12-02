package day04;

import java.util.Scanner;

public class Exam01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		// 스트링은 같다 할때 이퀄스로!! 숫자도 비교가 안됨.

		do {
			System.out.println("연산자를 입력해 주세요." + "1:" + "+  " + "2:" + "-  " + "3:" + "*  " + "4:" + "/  " + "5:"
					+ "%  " + "6:" + "종료");
			String op = scan.next();

			if (op.equals("6")) {
				break;
			}

			System.out.println("첫번째 정수를 입력하세요");
			int num1 = scan.nextInt();

			System.out.println("두번째 정수를 입력하세요");
			int num2 = scan.nextInt();
			if (num2 == 0 && (op.equals("4") || op.equals("5"))) {
				System.out.println("계산이 불가 합니다.");
				break;
			}

			switch (op) {
			case "1":
				System.out.println(num1 + num2);
				break;
			case "2":
				System.out.println(num1 - num2);
				break;
			case "3":
				System.out.println(num1 * num2);
				break;
			case "4":
				System.out.println(num1 / num2);
				break;
			case "5":
				System.out.println(num1 % num2);
				break;
			default:
			}
		} while (true);

	}
}
