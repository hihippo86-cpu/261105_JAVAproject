package day01;

public class Operator {

	public static void main(String[] args) {
		// 연산자
		//대입연산자 := 오른쪽에 있는 리터럴 값을 왼쪽의 변수에 저장
		// a=b , b변수의 값을 a변수로 덮어쓰기(대입,저장)
		//a=b는 되지만, 10=a는 안되
		int a=10;
		int b=20;
		a=30;
		a=b+10;
		System.out.println(a);
		System.out.println("a="+a); //연산의 결과는 스트링
		
		System.out.println(4+3);
		System.out.println(1-3);
		System.out.println(4/3);
		System.out.println(4%3);
		System.out.println(4/3.0);
		//정수/정수 는 소수점버림 ,  나머지는 소수점 안버림
		//캐스팅은 자료형변환( 변수앞에 괄호치고 더블,인트 등 넣어줌). - 연산시에만 바꾸고 싶을 때 사용하기.(소수점 문제,나머지 문제등의 이유로)
		//System.out.println((double)4/3); 이런식.
		//비교연산자의 결과는 항상 트루/펄스
	
		System.out.println(a>b);
		// || or 
		//System.out.println(a==b); a랑 b랑 같니 / System.out.println(!(a==b)); 결과를 반대로 대답해줘
		// && - 앤드, 모든조건이 참이어야 함, || or 하나만 참이어도 참
		// 증감연산자 (1씩 증가) ++a (증가된값 나옴) 랑 a++ (a값만 나옴 , 증가는 나중에 )은 결과값이 달라
		// 복합연산자 a = a+2, 
		//a += 2// a = a+2
		
		
	}

}
