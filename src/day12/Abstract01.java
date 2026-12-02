package day12;

public class Abstract01 {

	public static void main(String[] args) {
		// 추상클래스는 미완성 클래스
		// 추상클래스 키워드 : abstract
		// 추상클래스는 추상 매서드를 포함하는 클래스임.
		// 추상매서드는 선언부만 있고, 구현부가 없는 매서드
		// 객체 생성이 불가능함.

		Dog2 d = new Dog2("뽀삐", "강아지");
		// 상속받은 멤버변수의 접근제어자가 프로텍티트일 경우 this.멤버변수로 사용가능.
		d.printInfo();
		d.howl();
		d.eating("고기");

	}

}

class Dog2 extends Animal2 {

	private String eat;

	// 생성자
	public Dog2(String name, String category) {
		super.name = name;
		super.category = category;

	}

	@Override
	void howl() {
		// TODO Auto-generated method stub
		System.out.println(name + "의 울음소리 멍멍");

	}

	@Override
	void eating(String eat) {
		// TODO Auto-generated method stub
		this.eat = eat;
		System.out.println(name + "은 " + eat + " 좋아해요");
	}

}

//같은 패키지에 같은 이름의 클래스가 있으면 안됨.
//abstract : 상속용

abstract class Animal2 {
	protected String name;
	protected String category;

	public void printInfo() {
		System.out.println(name + "(" + category + ")");

	}

	// 추상매서드
	abstract void howl();

	abstract void eating(String eat);

}