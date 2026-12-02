package day06;

import java.util.Scanner;

public class Exam02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// jpg,png만 출력

		String[] filename = { "이것이자바다.java", "java의 정석.java", "array.txt", "array.java", "String.txt",
				"StringMethod.jpg", "ArrayMethod.jpg", "medhod.png", "javaMethod.png" };
		int cnt = 0;

		for (int i = 0; i < filename.length; i++) {
			String search = filename[i].substring(filename[i].lastIndexOf("."));
			if (search.equals(".jpg") || search.equals(".png")) {
				cnt++;
				System.out.println(filename[i]);
			}
		}
		if (cnt == 0) {
			System.out.println("그림파일이 없습니다.");
		}

	}
}
