package day01;

public class exam01 {

	public static void main(String[] args) {
		// %는 나머지를 나타냄 / 삼항연산자
		// number가 짝수인지 홀수인지 출력
		

		
		int number = 14;
		int result = number % 2;
		System.out.println(result);
		
		System.out.println(result == 0 ? "짝수" : "홀수");
		
		
		//System.out.println(number >= 60 ? "합격" : "불합격");
		
		//String pass = avg >=60 ? "합격" : "불합격";
		//System.out.println(pass);
		
	}

}
