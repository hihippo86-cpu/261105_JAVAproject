package day08;

import java.util.Arrays;
import java.util.Random;

public class Exam01 {

	// 1.랜덤수를 리턴하는 매서드
	public int makeRandom() {
		return (int) (Math.random() * 45) + 1;
	}

	// 2.중복확인매서드(T/F)
	public boolean check(int arr[], int num) {
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == num) {
				return true;
			}
		}
		return false;
	}

	// 3.배열을 매개변수로 받아 랜덤수 (1번 매서드 호출)를 넣고 2번매서드를 받아 중복도 안되도록 호츨

	public void fill(int arr[]) {
		for (int i = 0; i < arr.length; i++) {
			int r = makeRandom();

			if (!check(arr, r)) {
				arr[i] = r;
			} else {
				i--;
			}
		}
	}

	// 4. 배열을 출력하는 메서드
	public void print(int arr[]) {

		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + "  ");
		}

		System.out.println();
	}

	// 5. 당첨 확인하는 메서드 (바로 출력 됨.)

	public int ranking(int user[], int lotto[]) {
		if (user == null || lotto == null || user.length <= 0 || lotto.length <= 0) {
			System.out.println("배열오류");
			return -99999;
		}
		// 유저와 로또 배열위치가 바뀌어서 들어올 때 메세지를 넣고 싶어
		if (user.length >= lotto.length) {
			return -99999;
		}

		int count = 0; // 일치 개수 (보너스 제외)
		for (int i = 0; i < user.length; i++) {
			if (check(lotto, user[i])) {
				count++;
			}
		}
		// 순위확인
		switch (count) {
		case 6:
			return 1;
		case 5:
			if (check(user, lotto[lotto.length - 1])) {
				return 2;
			} else {
				return 3;
			}
		case 4:
			return 4;
		case 3:
			return 5;
		default:
			return 0;

		}

	}

	/*
	 * 1.랜덤수를 리턴하는 매서드(1~45) 2.중복환인매서드 ( 매개변수(배열,정수)를 주고 배열에 정수가 있는지 확인 (T/F) 3.배열을
	 * 매개변수로 받아 랜덤수 (1번 매서드 호출)를 넣고 2번매서드를 받아 중복도 안되도록 호츨 4.배열을 출력하는 매서드 -사용자번호 6개 1
	 * 2 3 4 5 6 -당첨번호 7개 1 2 3 4 5 6 [7] 이런식으로 출력 5.당첨을 확인하는 매서드 -사용자번호 를 당첨번호를 받아서
	 * 등수를 리턴하는 매서드 (등수를 리턴해도 되고 바로 출력해도 됨) 당첨 1등이 되려면 보너스 제외 후 6자리가 일치하면 1등(순서
	 * 상관없음) 5개 일치 +보너스번호 맞으면 2등 그냥 5개만 일치 3등 4개일치 4등 3개일치 5등 나머지는 꽝
	 */
	Random random = new Random();

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Exam01 e1 = new Exam01();

		// 배열 선언
		int user[] = new int[6];
		int lotto[] = new int[7];

		// 사용자 번호 생성
		e1.fill(user);

		// 당첨 번호 생성
		e1.fill(lotto);

		System.out.println("--유저번호--");
		e1.print(user);

		System.out.println("--당첨번호--");
		e1.print(lotto);

		// 등수 계산
		int ranking = e1.ranking(user, lotto);

		if (ranking == -99999) {
			System.out.println("배열오류!!");
		} else if (ranking == 0) {
			System.out.println("꽝!!");
		} else {
			System.out.println(ranking + "등 당첨!!!");
		}
	}
}