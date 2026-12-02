package day18;

import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.ArrayList;
import java.util.HashMap;

public class Lambda01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*람다식 : 이름이 없는 익명 함수를 간결하게 표현하는 방법. 
		 * 기본문법 (매개변수) -> {구현 또는 반환값}
		 * 매개변수의 타입 생략, 리턴타입 직접 적어주진 않음.
		 * 매개변수의 타입을 컴파일러가 문맥을 통해 추론
		 * 매개변수가 1개면 () 괄호 생략가능
		 * 실행문도 1줄이면 {} 중괄호 생략가능 (리턴도 생략 가능)
		 * a -> a+1;
		 * 
		 * 람다 : 외부 자료의 부수적인 영향을 주지 않도록 구현된 방식
		 * 스트림 : 자료의 대상과 상관없이 동일한 연산을 수행할 수 있도록 구성해주는 반복자
		 * - 앞의 매서드 연산의 리턴 값이 다음 매서드의 매개변수가 되는 형태 
		 * - 매서드 체이닝 기법 
		 * 
		 * (a,b) -> {return a+b;}
		 * (a)->{return a+1;}
		 * a -> {return a+1}
		 * 실행문이 한줄이면 리턴 생략가능
		 * a -> a+1;
		 * 
		 */		
		
		String email = "abc@naver.com";
		String result = email.substring(0, 5).concat("1111");
		System.out.println(result);
		
		
		List<Integer> list = new ArrayList<>();
		list.add(5);
		list.add(4);		
		list.add(3);
		list.add(2);
		
		
		System.out.println("---forEach---");
		list.forEach(n -> {System.out.println(n);});
		
		Consumer<Integer> method01 = (n) -> {
			System.out.println(n);
			
		};
		System.out.println("consumer를 구현한 출력");
		list.forEach(method01);
		
		//컨슈머 : 람다에서 사용되는 함수형 인터페이스.
		//BiConsumer :아이템 2개 받아서 처리
		//Function 
		//굳이 구현해서 쓰지 않음.(번거로움)
		
		
		Map<String,Integer> map = new HashMap<>();
		map.put("kim", 85);
		map.put("jung", 90);
		map.put("lee", 80);
		
		for (String key : map.keySet()) {
			System.out.println(key+ ":" +map.get(key));
			
		}
		map.forEach((k,v) -> {System.out.println(k+":" + v);});
		//함수형 인터페이스 구현
		Number sum =(a,b) ->{
			return a+b;
		};
		int s = sum.add(100, 200);
		System.out.println(s);
	}

}

//람다용 함수형 인터페이스 생성  -> 
@FunctionalInterface
interface Number{
	//매서드는 1개가능 , 여러개 안됨.
	int add (int a, int b);
	
}
