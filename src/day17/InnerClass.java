package day17;

public class InnerClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*클래스 내부에 클래스를 선언할 경우
		 * -외부 클래스가 직접 쓰려고 (필요에의해) 선언하는 경우가 많고, 다른 클래스에서 해당 내부 클래스의 사용이 없어, 외부만 (나만) 해당 클래스를 사용하려고 할 때.
		 * -중첩 클래스라고도 함.
		 * 
		 * 
		 * 
		 * 내부용이기 때문에 클래스를 private 로 선언하는 것을 권장.
		 * 내부클래스는 외부 클래스가 생성 된 후 생성됨.
		 *
		 * 
		 */
		Test test = new Test();
		test.usingClass();

	}

}

class Test{ //외부클래스
	private int num = 10;
	private TestInner inClass; //내부 클래스 객체를 저장할 멤버변수
	
	public Test() {
		inClass = new TestInner();
	}
	
	class TestInner{ //내부 클래스
		int innerNum = 100;
		
		void innerTest() {
			System.out.println("testClass num: "+ num);
			System.out.println("innerTestClass innerNum: "+ innerNum);
			//매서드는 내부에 다른 매서드를 가질 수 없음.
		}
		
		
		
	}

	
	public void usingClass() {
		//내부 클래스 객체를 통해서 호출
		System.out.println("Test class 에서 호출됨");
		inClass.innerTest();
	}
	
	
	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		this.num = num;
	}

	public TestInner getInClass() {
		return inClass;
	}

	public void setInClass(TestInner inClass) {
		this.inClass = inClass;
	}
	

}





