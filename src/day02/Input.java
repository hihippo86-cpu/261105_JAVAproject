package day02;

import java.util.Scanner;

public class Input {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//스캐너 열었으면 닫아야해!!
		
		Scanner scan = new Scanner(System.in);
		
		//스캐너를 이용해서 입력을 받을때 scan(객체명).기능(메서드)
		//scan.next(): 한문자만(한단어) 받아. 공백미포함. - 스트링
	    //scan.nextline(): 여러단어,공백 가능 - 스트링
		//scan.nextInt(): 정수입력 - 인트
		//scan.next자료형(): 해당자료형으로 입력 - 자료형
		
		//System.out.println("이름을 입력해주세요");
		//String name = scan.next();
		//System.out.println("내 이름은 "+ name );
		
		//System.out.println("점수를 입력해주세요");
		//int score = scan.nextInt();
		//System.out.println("내 점수는" + score +"점 입니다.");
		
		//나머지 데이터 버리는 작업 -scan.nextline(); (스캔.넥스트 한단어만 받는데 내가 두-세 단어 썼을때 남은 값이 다음 코드에 영향을 미쳐서 버려야해)
		
		
		//System.out.println("숫자를 입력해주세요");
	   //int number = scan.nextInt();

		//if (number % 2 == 0) {
		//	System.out.println("짝수");
		//} else {
		//	System.out.println("홀수");
		//}
		
		
		System.out.println("한글자만 입력하세요");
		char ch = scan.next().charAt(0);
		System.out.println("입력받은 글자>"+ch);
		
		
		
		scan.close();
	}

}
