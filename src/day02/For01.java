package day02;

public class For01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// 0-5
		// for (int i=0; i<=5; i++){
		// System.out.println(i);}

		// 1-10
		// for (int i=1; i<=10; i++){
		// System.out.print(i);}

		// 줄바꿈
		// System.out.println(); 요거 한줄 넣기

		// 1-10 중 짝수만
		for (int i = 1; i <= 10; i++) {
			if (i % 2 == 0) {
				System.out.println(i);
			}

		}

		// for문이 끝난 후에 sum 결과를 해달라고 ..
		int sum = 0;
		for (int i = 1; i <= 10; i++) {
			sum = sum + i;
		}
		System.out.print(sum);
	}
}
