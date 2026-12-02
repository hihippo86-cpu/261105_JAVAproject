package day10;

import java.util.Arrays;

public class ReportMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// report class 객체 생성 - 실행
		// 성적 산출 인원 > 3 (입력)
		// 이름 국어 영어 수학 합계 평균 등수
		// hong 89 78 88 0 0
		// kim 60 70 80 0 0
		// lee 80 80 70 0 0
		// Report[] = new Report[count];
		// Report 객체가 들어가는 배열
		// Report r = new Report ("이름",78,89,85);
		// Report[0] - r;
		// for문으로 랭킹 구하는건 메인에서.

		int count = 3;

		Report[] report = new Report[count];

		report[0] = new Report("kim", 70, 80, 90);
		report[0].sum();
		System.out.println(report[0].getSum());
		report[0].avg();
		System.out.println(report[0].getAvg());
		report[1] = new Report("hong", 80, 90, 75);
		report[2] = new Report("lee", 60, 55, 95);
		report[1].sum();
		report[1].avg();
		System.out.println(report[1].getSum());
		System.out.println(report[1].getAvg());
		report[2].sum();
		report[2].avg();
		System.out.println(report[2].getSum());
		System.out.println(report[2].getAvg());
		System.out.println(Arrays.toString(report));

		for (int i = 0; i < report.length; i++) {
			System.out.println(report[i]);
		}

		for (int i = 0; i < count; i++) {
			int r = 1;
			for (int j = 0; j < count; j++) {
				if (report[i].getAvg() < report[j].getAvg()) {
					r++;
				}
			}		report[i].setRanking(r);
		}
		System.out.println(report[0].getRanking());
		System.out.println(report[1].getRanking());
		System.out.println(report[2].getRanking());
		
		System.out.println("이름\t국어\t영어\t수학\t합계\t평균\t등수");
		
	}

}
