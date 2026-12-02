package day11;

public class Class06 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//객체를 생서알 때 값을 초기화 하는 방법
		/*-기본값,명시적 초기값,초기화 블럭,생성자
		 * 
		 * 
		 * 1.기본값 : 멤버변수를 선언하면 컴파일러가 기본적으로 주는 값
		 *    점수 = 0, 객체 = null, boolean = false.
		 *    
		 * 2.명시적 초기값 : 내가 직접 값을 명시해주는 값
		 *    brand = LG;
		 *    
		 * 3.초기화 블럭 {중괄호 이용하여 초기값 지정}  = 멤버변수 초기화 
		 * 
		 * 4.생성자 : 객체를 생성할 때 호출하여 초기값을 지정
		 *    new 객체 호출할 때 딱 한번만 호출
		 * 
		 * 초기값 우선순위 (4가지가 함께 있다면..)
		 * 기본값 < 명시적 초기값 < 초기화 블럭 < 생성자 (가장 우선순위가 높음)
		 * 
		 * 
		 * 
		 * 
		 */
	}

}

class Student{
	private String gigum = "부평"; // 명시적 초기값. 내가 직접 넣었음
	private String name;
	private int age;
	private String birth;
	
	{
	//여기가 초기화 블럭 영역
		this.name = "미상";
		this.age = 20;
		this.birth = "없음";
	}
	public Student (String name,int age) {
		this.name = name;
		this.age = age;
	}
	
}