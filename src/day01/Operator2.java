package day01;

public class Operator2 {

	public static void main(String[] args) {
		// 
		
		int kor = 123 ;
		int eng = 234 ;
		int math = 345 ;
		System.out.println(kor+eng+math);
		System.out.println((kor+eng+math) /3.0);
		System.out.println((kor+eng+math) /(double)3);
		
		
		//합계를 변수로 선언 
		int total = kor + eng + math;
		double avg = total / (double)3 ;
		System.out.println(total);
		System.out.println("합계는" + total);
		
		
		//삼합연산자를 이용하여 평균이 60이상이면 합격 아니면 불합격
		
		//System.out.println(a==b ? "a와 b가 같습니다." : "a와 b는 다릅니다.");
		
	     System.out.println(avg >= 60 ? "합격" : "불합격");
	     String pass = avg >= 60 ? "합격" : "불합격";
		System.out.println(pass);
		
		
		
	}

}
