package day11;

import java.util.Arrays;

public class CardPack {

	// 52장의 카드 객체를 배열로 저장하는 팩
	// 하트 a ~ 하트 k
	// 다디아 a ~ 다이아 k
	// 클로버 a ~ 클로버 k
	// 스페이스 a ~ 스페이스 k
	// 멤버변수 : 52장의 카드 객체를 담을 수 있는 배열 + 번지
	// 생성자 : 팩의 초기값을 52장의 카드로 초기화
	// 메서드 1. 카드를 섞는 기능.
	// 2. 플레이어에게 한장씩 나눠주는 기능
	// 3. 나눠준 카드 회수

	// 멤버변수 : 52장의 카드 객체를 담을 수 있는 배열 및 번지
	private Card[] pack = new Card[52];
	private int index;

	// 생성자
	public CardPack() {
		String[] shape = { "♥", "◆", "♣", "♠" };
		//i는 shape의 인덱스 번지 나타냄. j는 숫자 1~13까지
		for (int i = 0; i < shape.length; i++) {
			for (int j = 1; j <= 13; j++) {
				Card c = new Card();
				c.setShape(shape[i]); //i를 shape으로 세팅해줘
				c.setNum(j); //j는 넘버로 세팅해줘
				pack [index] = c;
				index++;
			}
		}
	}

	// 카드 섞는 기능 (배열안 값을 랜덤으로 자리바꾸기)
	public void shuffle() {
		for (int i = 0; i < pack.length; i++) {
			int random = (int) (Math.random() * pack.length);
			//교환
			Card tmp = pack[i];
			pack[i] = pack[random];
			pack[random] = tmp;

		}
	}
	
	// 플레이어에게 한장씩 나눠주는 기능 (팩 배열에 가장 끝 번지의 카드 1장을 리턴하는것. 리턴타입 :카드 한장)
	public Card pick() {
		if(index ==0) {
			return null; //카드 한장씩 주다가 0장 되면 더이상 줄 것이 없으니까
		}
		
		index--; //51번지로 다시 만든다음에
		return pack[index];
	} 
	
	// 카드 회수 기능 (인덱스 회복 - 52로 회복)
	public void init(){
		index = 52;
		
	}
	
	
	

	@Override
	public String toString() {
		return "[" + Arrays.toString(pack) + ", index=" + index + "]";
	}

	public Card[] getPack() {
		return pack;
	}

	public void setPack(Card[] pack) {
		this.pack = pack;
	}

	public int getIndex() {
		return index;
	}

	public void setIndex(int index) {
		this.index = index;
	}
	

	
	
	


}
