package day12;

public class Order extends Product {
	

	private int ea;
	private int totalPrice;
	
	public Order() {
	} // 기본 생성자
	
	
//	class Dog extends Animal {
//		// 부모생성자 호출하기 super()
//		public Dog(String name, String category) {
//			super(name, category);
//		}
	
	
	public Order(String name, int ea, int price) {
		super(name,price);
//		super.setName(name);
//		super.setPrice(price);
		this.ea = ea;
		totalPrice = ea*price;
	}
	
	public int getEa() {
		return ea;
	}


	public void setEa(int ea) {
		this.ea = ea;
	}


	public int getTotalPrice() {
		return totalPrice;
	}


	public void setTotalPrice(int totalPrice) {
		this.totalPrice = totalPrice;
	}


	public int totalPrice(){
		totalPrice = getPrice() * ea;
		return totalPrice;
	}
}
