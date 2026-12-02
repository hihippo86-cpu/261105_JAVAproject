package day07;

public class Method01 {
	
	//매서드 작성 위치.
	//두 정수가 주어지면 두 수의 합을 리턴하는 메서드 만들기. 
	//매개변수 두 정수 
	//매서드명 sum
	//리턴타입 합
	
	public int sum (int a , int b) {
		return a + b;
	}
	
	//두 정수가 주어지면 두 수의 합을 출력하는 메서드 만들기.
	//매개변수 두 정수
	//매서드명 프린트
	//리턴타입 보이드	//void - 리턴할 값이 없다.
	
	public void print (int a , int b) {
		 System.out.println(a + b);
	}

	
	//매개변수가 없는 케이스. 리턴은 있는..
	//매개변수 없음
	//매서드 명 sum3
	//리턴타입 은 합
	
	public int sum3() {
		int a = 5;
		int b = 3;
		return a + b;
		}
	
	
	//매개변수 없고 리턴도 없는 케이스. 합출력
	//매개변수 없음
	//매서드명 sum4
	//리턴타입 없어 . 보이드
	public void sum4() {
		int a = 10;
		int b = 20;
		System.out.println(a+b);
	}
	
	
	public static void main(String[] args) {
		// 실행용 메서드
		
		int num1 = 100;
		int num2 = 80;
		
		   Method01 m = new Method01();
		   int sum = m.sum (num1, num2);
		   System.out.println(sum);  //sum1
		   
		   m.print(num1, num2); //print
		   
		   int sum1 = m.sum3();
		   System.out.println(sum1);   //sum3

		   m.sum4(); //sum4
		

	}

}
