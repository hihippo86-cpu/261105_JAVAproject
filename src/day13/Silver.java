package day13;

public class Silver extends Customer {

	public Silver(String customerId, String customerName) {
		super(customerId, customerName);
		super.setGrade("Silver");
		super.setPointRatio(0.01);
	}
}

//class Dog extends Animal {
//	// 부모생성자 호출하기 super()
//	public Dog(String name, String category) {
//		super(name, category);
//	}
