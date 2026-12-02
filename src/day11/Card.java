package day11;

public class Card {
	/*
	 * 카드 만들기 숫자 (1~13), 1(A), 11(J),12(Q),13(K) 모양 4가지 ♥, ◆,♣,♠
	 * 
	 * 하트를 주고 1을 주면 - 하트 A 하트를 주고 5를 주면 - 하트 5 클로버 주고 11을 주고 - 클로버 J 범위에 없는 모양이면 무조건
	 * 하트로 변경됨 범위에 없는 숫자면 무조건 ->1 -> A 로 변경
	 * 
	 * 멤버변수 ; 숫자 int num , 모양 String shape 게터,세터,투스트링 출력메서드 : 숫자가 입력되면 A J Q K 가
	 * 입력되면 영어로 변경해서 출력
	 */

	private int num;
	private String shape;

	public Card() {
		this.num = 1;
		this.shape = "♥";
	}

	// 프린트 메서드 만들기
	// 숫자가 입력되면 A J Q K 가 입력되면 영어로 변경해서 출력
	public void printCard() {
		if (num == 1) {
			System.out.println(shape + "A");
		} else if (num == 11) {
			System.out.println(shape + "J");
		} else if (num == 12) {
			System.out.println(shape + "Q");
		} else if (num == 13) {
			System.out.println(shape + "K");
		} else {
			System.out.println(shape + num);
		}

	}

	public int getNum() {
		return num;
	}

	// 범위설정 여기서
	public void setNum(int num) {
		if (num >= 1 && num <= 13) {
			this.num = num;
		} else {
			this.num = 1;
		}
	}

	public String getShape() {
		return shape;
	}

	// 범위설정 여기서
	public void setShape(String shape) {
		if (shape.equals("♥") || shape.equals("◆") || shape.equals("♣") || shape.equals("♠")) {
			this.shape = shape;
		} else {
			this.shape = "♥";
		}

	}

	@Override
	public String toString() {
		return num + shape ;
	}
}
