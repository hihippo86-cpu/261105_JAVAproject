package day08;

public class Method03 {
	/*변수의 종류
	 * 지역변수 : 메서드 안에서 사용
	 * 매개변수 매서드에서 전달받는 변수
	 * 맴버변수 : 클래스의 속성
	 * 모든변수의 스코프는 {} 중괄호 안 
	 */
	
	//변수가 무엇을 저장하냐에 따라 분류
	//일반변수 : 값을 저장 (기본 8개 자료형)
	//참조변수 : 주소를 저장 (그 외)
	
	
	int a; //멤버 변수

//	System.out.println("숫자를 입력해 주세요");
//	int dan= scan.nextInt();
//		for(int i =1; i<=9;i++) {
//		System.out.println(dan+ "x"  + i +  "=" + dan*i);
//	}


	//리턴타입 : 보이드
	//매서드명 : mul
	//매개변수 : 들어가는 정수 한개의 값
	//구구단 출력하는 메서드 - 정수 하나를 주면 입력 받아 해당 정수의 구구단을 출력
	
	public void mul (int num) {
		for(int i =1; i<=9;i++) {
			System.out.println(num + "x"  + i +  "=" + num*i);
		}
	} 
	
	public static void main(String[] args) { //매개변수
		// TODO Auto-generated method stub
		
		int num = 0; //지역변수

		Method03 m = new Method03();

		for(int i=2; i<10; i++) {
			m.mul(i);
		}

	}

}
