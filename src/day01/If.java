package day01;

public class If {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int number = 10;

		if (number % 2 == 0) {
			System.out.println("짝수");
		} else {
			System.out.println("홀수");
		}

		// number 0보다 크 면 양수
		// 0보다 작으면 음수
		// 나머지는 0
		// else if (조건식)

		int numbers = 10;
		if (numbers > 0) {
			System.out.println("양수");
		} else if (number < 0) {
			System.out.println("음수");
		} else {
			System.out.println("0");

		}
	}
}