package day12;

public class Super01 {

	public static void main(String[] args) {
		// 상속 : 부모의 멤버를 자식에게 물려주는 것. (멤버변수와 메서드) (생성자는 줄 수 없음!)
		/* -클래스의 확장 개념
		 * -상속을 하는 이유 :코드의 재사용,중복 제거,유지보수 유리
		 * 
		 * Class A (자식) extends B(부모){
		 * 구현;
		 * }
		 * 
		 * 
		 * 상속 키워드 : extends 
		 * 상속을 받으면 부모의 멤버변수와 메서드를 사용할 수 있다
		 * -부모의 접근제어자가 private 면 자식도 접근 불가능.
		 * -접근제어자 protected 는 상속받는 자식에게 허용하는 제어자
		 * 상속은 다닝ㄹ상속이 원칙
		 * 
		 * 
		 * 
		 */
			
		 B b = new B(); //부모클래스 객체
		 b.c = 10;
		 b.d = 20;
		 b.e = 30;
		 b.print();
		 System.out.println(b);
		 A a = new A(); //자식클래스 객체
		 System.out.println(a);
		 a.c = 1;
		 a.d = 2;
		 a.e = 3;
		 System.out.println(a);
		 a.printA();
		 
	}

}
//자식
class A extends B{
	private int num1, num2;
	
	//내 메서드 생성
	public void printA() {
		//부모의 멤버변수 가져와서 직접 출력하기.(super.멤버변수)
		System.out.println("-- A 객체에서 출력 --");
		super.setA(111);
		super.setB(222);
		super.setC(333);
		System.out.println("a=" + super.getA());
		System.out.println("b=" + super.getB());
		System.out.println("c=" +super.getC());
	}
	
	
	
	
	
	//부모 프린트를 가져와서 내 멤버변수를 추가해서 출력하기.
	@Override //부모의 출력기능 가져왔어! 거기에 내가 원하는 기능 추가
	//super 키워드 - 부모의 값을 가져올 때 사용하는 키워드
	//this 는 내꺼. 내 멤버 지칭할 때 사용
	public void print() {
		// TODO Auto-generated method stub
		super.print();
		System.out.println("num1: " +num1+", num2: "+num2);
	}

	public int getNum1() {
		return num1;
	}


	public void setNum1(int num1) {
		this.num1 = num1;
	}

	public int getNum2() {
		return num2;
	}

	public void setNum2(int num2) {
		this.num2 = num2;
	}

	@Override
	public String toString() {
		return "A [num1=" + num1 + ", num2=" + num2 + ", c=" + c + ", d=" + d + ", e=" + e + "]";
	}


}

//부모
class B{
	private int a , b; //나만 사용
	protected int c , d; //자식도 가능
	public int e ; 
	
	public void print() {
		System.out.print("a:"+a+" ");
		System.out.print("b:"+b+" ");
		System.out.print("c:"+c+" ");
		System.out.print("d:"+d+" ");
		System.out.print("e:"+e+" ");
		System.out.println();
		
	}
	
	
	
	public int getA() {
		return a;
	}
	public void setA(int a) {
		this.a = a;
	}
	public int getB() {
		return b;
	}
	public void setB(int b) {
		this.b = b;
	}
	@Override
	public String toString() {
		return "B [a=" + a + ", b=" + b + ", c=" + c + ", d=" + d + ", e=" + e + "]";
	}
	public int getC() {
		return c;
	}
	public void setC(int c) {
		this.c = c;
	}
	public int getD() {
		return d;
	}
	public void setD(int d) {
		this.d = d;
	}
	
}