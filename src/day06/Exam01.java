package day06;

import java.util.Scanner;

public class Exam01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 파일명을 저장하고 있는 배열
		// 검색어를 입력하면(스캐너) 해당 검색어를 포함하고 있는 파일을 출력 (컨테인즈 사용)
		// 포함파일이 없다면 "일치하는 항목이 없습니다."출력
		// contains(): 해당 문자를 포함하고 있는지 확인. 있으면 true, 없으면 false.
		// System.out.println(email.contains("hi"));

		Scanner scan = new Scanner(System.in);

		String[] filename = { "이것이자바다.java", "java의 정석", "array.txt", "array.java", "String.txt", "StringMethod.jpg",
				"ArrayMethod.jpg", "medhod.png", "javaMethod.png" };
		int cnt = 0;

		System.out.println("단어를 입력하세요.");
		String search = scan.next();

		for (int i = 0; i < filename.length; i++) {
			if (filename[i].contains(search)) {
				cnt++;
				System.out.println(filename[i]);

			}

		}
		System.out.println(cnt);
		if (cnt == 0) {
			System.out.println("찾는값이 없습니다.");
		}
		scan.close();
	}

}
