package day13;

public class CustomerMain {
	public static void main(String[] args) {

//		Silver s = new Silver("1111", "홍길동");
//		s.calculatePoint(10000);
//		s.printInfo();
//		
//		s.calculatePoint(10000);
//		s.printInfo();
//
//		Gold g = new Gold("2222", "냥냥냥");
//		g.calculatePoint(10000);
//		g.printInfo();
		
		
//		Vip v = new Vip("3333","중요해");
//		int result = v.calculatePoint(10000);
//		v.printInfo();

		
		Vip c = new Vip ("111", "홍길동");
		int price = c.calculatePoint(10000);
		System.out.println("지불금액 : "+price);
		c.printInfo();
		System.out.println("------------------------");
		Customer[] customers = new Customer[10];
		customers[0] = c;
		customers[1] = new Customer("222","최순자");
		customers[2] = new Gold("112","금자");
		customers[3] = new Gold("333","김영이");
		customers[4] = new Customer("444","김철수");
		customers[5] = new Customer("555","이순신");
		customers[6] = new Vip("666","장보고");
		customers[7] = new Customer("777","신말자");
		customers[8] = new Customer("888","박혁거");
		customers[9] = new Vip("999","이진수");
		
		System.out.println("-- 지불금액과 포인트 금액 계산 --");
		int price1 = 100000;
		for(int i=0; i<customers.length; i++) {
			int salePrice = customers[i].calculatePoint(price1);
			System.out.println("지불금액 : "+salePrice);
			customers[i].printInfo();
			System.out.println();
		}
		
		 price1 = 50000;
		for(int i=0; i<customers.length; i++) {
			int salePrice = customers[i].calculatePoint(price1);
			System.out.println("지불금액 : "+salePrice);
			customers[i].printInfo();
			System.out.println();
		}
		
		// 다운 캐스팅 
		// 상담사 짱아(1) => 철이(3)
		for(int i=0; i<customers.length; i++) {
			
		}
		
		// VIP 고객 리스트 출력
		System.out.println("-------------vip리스트--------------");
		for (int i =0; i<customers.length;i++) {
			if(customers[i] instanceof Vip) {
				customers[i].printInfo();
			}
			
		}
	}
}