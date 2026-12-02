package day11;

public class CardMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		Card c = new Card();
//		System.out.println(c);
//		c.setShape("♠");
//		c.setNum(3);
//		c.printCard();
//		
//		
//		c.setShape("★");
//		c.setNum(99);
//		c.printCard();
//		
//		c.setShape("♠");
//		c.setNum(11);
//		c.printCard();
//	
//		c.setShape("♠");
//		c.setNum(12);
//		c.printCard();
//		
//		c.setShape("♠");
//		c.setNum(13);
//		c.printCard();
//		
//	    c.printCard();
		
	    
	    CardPack cp = new CardPack(); //카드팩 객체 생성
//	    System.out.println(cp);
//	    
//	    cp.getPack()[0].printCard();
	    cp.shuffle();
	    System.out.println("딜러가 카드를 섞고 있습니다.");
	    System.out.println(cp);
	    
	    
	    System.out.println("딜러가 카드를 나누고 있습니다.");
	    System.out.println("player1 카드 pick");
	    cp.pick().printCard();
	    System.out.println("player2 카드 pick");
	    cp.pick().printCard();
	    System.out.println("player3 카드 pick");
	    cp.pick().printCard();
	    
	    cp.init();
	    System.out.println(cp);
	}

}
