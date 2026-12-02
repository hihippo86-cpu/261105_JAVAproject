package day10;

import java.util.Arrays;

public class StudentMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//학생 정보를 관리하기 위한 클래스
		//학생의 기본정보 : 이름, 전화번호, 주소, 생년월일
		//학원정보 : 학원명 (final)= "더조은" , 부평지점
		//수강정보 : 수강과목 [5] (여러개 가능) , 기간 [5] 2026.11.2.~2027.5.17 (같은 번지는 같은 값으로 인지)
		
		//ex. 홍길동,010-1111-1111, 인천, 000505
		//    더조은, 인천지점
		//    AI 풀스택, 2026.11.2.~2027.5.17 
		//    JAVA, 2026.10.01 ~ 2026.11.01 
		
		
		//Report[] report = new Report[count];
		
		Student s1 = new Student ("홍길동", "010-1111-1111", "인천시 서해구", "2000-09-09");
		s1.printInfo();
		s1.printAcademy();

		System.out.println(s1.getName());
		System.out.println(s1.getAddress());
		System.out.println(s1.getBirth());
		System.out.println(s1.getPhoneNum());
		System.out.println(s1.getAcademy());
		System.out.println(s1.getBranch());
		
		s1.subjectInfo("AI", "2026-11-02~2027-05-17");
		s1.subjectInfo("java", "2025-11-02~2026-05-17");
		s1.subjectInfo("파이썬", "2024-11-02~2025-05-17");
		s1.subjectInfo("프론트엔드", "2023-11-02~2024-05-17");
		s1.subjectInfo("백엔드", "2022-11-02~2023-05-17");
//		s1.subjectInfo("api", "2021-11-02~2022-05-17");
		
//		s1.checkSubject();
		System.out.println(Arrays.toString(s1.getSubject()));
		System.out.println(Arrays.toString(s1.getPeriod()));
		System.out.println(s1);

	}

}
