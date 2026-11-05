package day01;

public class HelloWorld {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//메서드=함수
		// 실행을담당 (콘솔실행)
		//여러줄 주석
		 //자바는 페기지 안에 클라스안에 메서드가 있어야 함 (패키지>클라스>매서드)
		 // 메인 은 실행을 담당
		//println() 괄호안의값을 출력(줄바꿈포함)
		//print() 괄호안의값을 출력(줄바꿈 미포함)
		//
		 
	//자바에서 마지막 끝처리는 세미콜론 ;
		System.out.println(12345);
	//문자는 큰따옴표, 한글자의 문자는 작은따음표

		System.out.println("helloworld");
		System.out.println('a');
		System.out.println("a");
		//문자는 String 클래스 사용
		// = 은 대입의 의미 오른쪽의 리터럴 값은 왼쪽 변수에 넣는다
		int number = 10;
		System.out.println(number);
		number = 20;
		System.out.println(number);
		
		String str = "abc";
		System.out.println(str);
		
		byte b =20;
		short s = 100;
		long l = 100; //접미사 l/L 붙여도 되고 안해도 됨
		float f = 1.1f; //플롯은 접미사 f/F 꼭 붙이기
		double d = 1.1;
		char c = 'a';
	}
	
}
