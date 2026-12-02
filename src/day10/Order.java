package day10;

public class Order {
	//주문클래스
	//상품명,개수,가격(판매금액),금액(개수*가격)
	
	//주문추가 할 수 있어야 함
	
	
	private String name;
	private int ea;
	private int price;
	private int totalPrice;
	
	public Order() {
	} // 기본 생성자
	
	public Order(String name, int ea, int price) {
		this.name = name; //this.name = p.get.name(); 
		this.ea = ea;
		this.price = price;
	}
	
		
	public int totalPrice(){
		totalPrice = price * ea;
		return totalPrice;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getEa() {
		return ea;
	}

	public void setEa(int ea) {
		this.ea = ea;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public int getTotalPrice() {
		return totalPrice;
	}

	public void setTotalPrice(int totalPrice) {
		this.totalPrice = totalPrice;
	}

	@Override
	public String toString() {
		return "Order [name=" + name + ", ea=" + ea + ", price=" + price + ", totalPrice=" + totalPrice + "]";
	}
	
	
}
