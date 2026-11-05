package day02;

import java.util.Scanner;

public class exam01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Scanner scan = new Scanner(System.in);
		
		
		System.out.println("국어 점수를 입력해주세요");
		int kor = scan.nextInt();
		if (kor >= 0 && kor <= 100) {
			System.out.println("영어점수를 입력하세요.");
			int eng = scan.nextInt();
			if (eng >= 0 && eng <= 100) {
				System.out.println("수학점수를 입력하세요");
				int math = scan.nextInt();
				if (math >= 0 && math <= 100) {
					System.out.println(kor + eng + math);
					System.out.println((kor + eng + math) / 3.0);
				}

				else
					System.out.println("잘못된 점수입니다.");

			}			else
				System.out.println("잘못된 점수입니다.");

		}			else
			System.out.println("잘못된 점수입니다.");
	}
}
