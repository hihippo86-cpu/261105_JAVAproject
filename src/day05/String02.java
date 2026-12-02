package day05;

import java.util.Arrays;

public class String02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// toLowerCase() / toUpperCase() :대소문자 변환
		System.out.println("JPG".toLowerCase());
		System.out.println("jpg".toUpperCase());
		
		//isEmpty():값이 비어있는지 확인.(공백도 있는것으로 간주)
		System.out.println("".isEmpty()); //비었으니까 트루
		System.out.println(" ".isEmpty());//펄스, 공백도 한칸 인정
		
		//isBlank():공백 비어있는것으로 간주. 공백만 찾아
		System.out.println("".isBlank()); //블랭크 =트루
		System.out.println(" ".isBlank());//블랭크 =트루
		System.out.println("asd".isBlank()); //공백없어 펄스
		
		//trim() :불필요한 공백 제거
		System.out.println("       ab".trim());
		
		//replace():글자를 변환해줘
		System.out.println("2026-11-09".replace("-", "/")); //- 를 /로 바꾸고 싶어요.
		
		//split:특정값으로 나누기.- 배열로 리턴해줌
		String str = "apple , banana , kiwi , orange";
		String[] arr = str.split(","); //쉼표를 기준으로 잘라주세요.
		System.out.println(Arrays.toString(arr)); 
		System.out.println(Arrays.toString(str.split("")));
		
		//문자를 숫자로 변환 - Integer.parseInt()
		String num = "123";
		int num2 = Integer.parseInt(num);
		System.out.println(num2); //스트링을 인티져로 바꾸기
		
		//숫자를 문자로 변환 - String.valueOf()
		String num3 = String.valueOf(num2);
		System.out.println(num3);  //인티져를 스트링으로 바꾸기
		
		//instanceof : 같은 클래스 인지 비교하는 연산자. (클래스 자료형만 가능)
		System.out.println(num3 instanceof String);
		
	}

}
