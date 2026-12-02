package day14;

import day07.Method01;

public class Exception03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//예외처리 연습
		
		//두 점수와 연산자를 입력받아 , +-*/%의 연산결과를 리턴하는 메서드
		// /%연산자일 경우 피연산자가 0이면 exception오류 처리 . (예외처리는 메서드에서 해도 됨)

		   Method m = new Method();
		   int a = 10;
		   int b = 0;
			
		try {
			System.out.println("try 안 영역");
			System.out.println(m.add(a, b));
			System.out.println(m.sub(a, b));
			System.out.println(m.mul(a, b));
			// 예외발생시점
			System.out.println(m.div(a, b));
			System.out.println(m.rem(a, b));
		} catch (Exception e) {
			// 예외가 발생했을때만 출력
			System.out.println("catch 안 영역");
			// 예외 발생여부를 알리는 출력
			// => / by Zero  (syso 미포함)
			System.out.println(e.getMessage());
			e.printStackTrace(); // 예외문구를 출력 (syso 포함)
			System.out.println("0으로 나눌 수 없습니다."); // 사용자 문구
		}
		
		System.out.println("try 바깥 영역");
		System.out.println("이후 실행되어야 하는 구문");
		
	}

}


class Method{
	
	
	public int add(int a, int b) {
		return a + b;
	}

	public int sub(int a, int b) {
		return a - b;
	}

	public int mul(int a, int b) {
		return a * b;
	}

	public double div(int a, int b) {

		return a / b;
	}
	
	public int rem(int a, int b) {

		return a % b;
	}
	
	
}



