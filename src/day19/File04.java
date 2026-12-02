package day19;

import java.io.File;

public class File04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//파일객체 :경로 +파일명+확장자 +내용
		//파일구분자 : 운영체제마다 다름. 
		//file.separator :파일 구분자 자동 생성 메서드
		
		File file = new File("C:\\Users\\tj-bu-703-10\\eclipse-workspace\\javaproject");
		
		System.out.println(file.getName());//파일명+확장자
		System.out.println(file.getPath());//경로+파일명+확장자
		System.out.println(file.getParent());//경로만
	}

}
