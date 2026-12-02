package day11;

public class Method08 {
	
	public int fact (int num) {
		if(num == 0 || num == 1) {
			return 1;
		}
		
		int result = 1;
		for (int i=2; i<=num; i++) {
			result = result * i;
		}
		return result; 
						
	}
	
	//재귀매서드로 변경하기
	public int factorial (int num) {
		if(num == 0 || num == 1) {
			return 1;
		}
		
		return num * factorial(num-1);
		
	}
	
	// fact : 숫자를 입력 받아 1~자신의 숫자까지 곱한 값을 리턴하는 메서드.
	

	public static void main(String[] args) {
		// 재귀메서드: 메서드 안에 자신의 메서드를 호출하는 메서드. (무한반복)
		//! : 팩토리얼 
		//   -1부터 자신의 수까지 곱한 값을 리턴
		//  0! = 결과는 1
		// 1! = 1
		// 2! = 1*2
		// 3! = 1*2*3
		//4! = 1*2*3*4
		//5! = 1*2*3*4*5
		
		Method08 m = new Method08();
		System.out.println(m.fact(4));
		System.out.println(m.factorial(4));

	}

}
