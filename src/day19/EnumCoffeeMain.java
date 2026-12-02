package day19;

import java.util.ArrayList;
import java.util.List;

public class EnumCoffeeMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// 커피 메뉴(가격)을 enum 클래스를 완성
		// 주문 클래스 커피에 대한 메뉴,수량 가격 ->출력 (order 클래스)

		List<Order> orderList = new ArrayList<>();
		Order o = new Order(Coffee.AMERICANO, 1);
		System.out.println(o);
		

		// 메뉴 추가 -> 출력
		// 총금액 출력
	}

}

class Order {

	private Coffee coffee;
	private int count;

	public Order(Coffee coffee, int count) {
		this.coffee = coffee;
		this.count = count;

	}
	//가격계산 매서드
	public int getTotal() {
		return coffee.getPrice() * count;
	}

	public Coffee getCoffee() {
		return coffee;
	}

	public void setCoffee(Coffee coffee) {
		this.coffee = coffee;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

	@Override
	public String toString() {
	    return coffee + "*" + count + "=" + getTotal();
	}
}