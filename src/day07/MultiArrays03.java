package day07;

import java.util.Scanner;

public class MultiArrays03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 성적표 만들기. 전체인원 3명. 인원수만큼 배열 생성
		// 이름 국어 영어 수학 합계 평균 등수
		// hong 89 78 88 0 0
		// kim 60 70 80 0 0
		// lee 80 80 70 0 0

		// 이름,국 영 수 점수 입력받아 합계 평균 등수
		// 각각의 필요한 배열을 따로 생성하여 같은 번지의 학생은 같은 값으로 정의

		Scanner scan = new Scanner(System.in);
		String name[] = new String[3];
		int[] kor = new int[3];
		int[] eng = new int[3];
		int[] math = new int[3];

		for (int i = 0; i < name.length; i++) {
			System.out.println("이름을 입력하세요.");
			name[i] = scan.next();

			System.out.println("국어점수를 입력하세요.");
			kor[i] = scan.nextInt();

			System.out.println("영어점수를 입력하세요.");
			eng[i] = scan.nextInt();

			System.out.println("수학점수를 입력하세요");
			math[i] = scan.nextInt();
		}

		int[] sum = new int[3];
		double[] avg = new double[3];

		for (int i = 0; i < name.length; i++) {
			sum[i] = kor[i] + eng[i] + math[i];
			avg[i] = sum[i] / 3.0;
		}

		int ranking[] = new int[3];

		for (int i = 0; i < avg.length; i++) {
			int r = 1;
			for (int j = 0; j < avg.length; j++) {
				if (avg[i] < avg[j]) {
					r++;

				}
			}
			ranking[i] = r;

		}

		System.out.println("이름\t국어\t영어\t수학\t합계\t평균\t등수");
		for (int i = 0; i < 3; i++) {
			System.out.print(name[i] + "\t");
			System.out.print(kor[i] + "\t");
			System.out.print(eng[i] + "\t");
			System.out.print(math[i] + "\t");
			System.out.print(sum[i] + "\t");
			System.out.printf("%.2f\t", avg[i]);
			System.out.println(ranking[i]);

		}
	}
}
