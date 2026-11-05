package day01;

public class Casting {

	public static void main(String[] args) {
		// a = b 두변수의 자료형이 맞지 않다면 오류
		//Integer.parseInt(null) -스트링을 넣으면 내가  인티저로 바꿔줄꼐!

		
		String str = "123";
		int strNumber = Integer.parseInt(str);
		System.out.println(strNumber+10);
	}

}
