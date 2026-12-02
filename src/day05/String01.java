package day05;

public class String01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		String str = "abd d efg h";
		//공백도 한칸 포함
		System.out.println(str.length());
		
		//charAt(index번지수)
		System.out.println(str.charAt(0)); //0번지에 있는거 불러오기 (한글자만)
		System.out.println(str.charAt(3)); //공백 출력
		
		
		//substring :원하는 문자를 추출
		System.out.println(str.substring(6)); //시작값만 주면. 시작시점부터 ~ 끝까지 (6부터 끝까지)
		System.out.println(str.substring(6, 9)); //시작값,끝 값 +1 입력. 6,9 치면 6부터 8까지. 항상 마지막은 미포함
		//프로그램 언어들은 시작은 포함, 끝은 미포함이 많아 !!
		
		//equals() :두 문자가 같은지 비교. 주소안 객체 값을 비교. 대소문자 다 구분함. (대문자 A랑 소문자 a는 다름)
		//참조 자료형에서 == 는 주소가 같은지 비교.
		//true , false 로 리턴
		
		System.out.println(str.equals("abc"));
		System.out.println(str.substring(0,1).equals("a"));
		
		//indexOf() : 내가 원하는 문자의 위치(인덱스 값이 몇번인지를 찾아줘) , 찾는 값이 많으면 맨 처음것만 줘. 찾는값이 없으면 -1 리턴함.
		
		System.out.println(str.indexOf("a"));
		System.out.println(str.indexOf("a",3));  //a를 찾는데 3번째부터 찾아
		
		//lastindexOf() : 뒤에서 부터 찾아
		
		String email = "hihippo86@gmail.com";
		System.out.println(email.substring(0,email.indexOf("@"))); 
		System.out.println(email.substring(email.indexOf("@")+1));
		
		//compareTo(): str.compareTo("str2") : 사전순으로 비교값보다 앞에 있으면 - 붙여주고, 같으면 0 , 뒤에 있으면 + 붙여줘
		
		System.out.println("a".compareTo("b")); // a는 b보다 -1칸 .
		System.out.println("z".compareTo("c")); //사전순으로 뒤,앞에 있는지 따짐
		
		//contains(): 해당 문자를 포함하고 있는지 확인. 있으면 true, 없으면 false.
		
		System.out.println(email.contains("hi"));
		
		//concat :이어붙이기. +연결연산자와 같은 의미
		System.out.println("a".concat("bc")); 
		
		
	}

}
