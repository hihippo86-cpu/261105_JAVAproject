package day04;

public class For04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int number = 10;
		for (int i=1;i<=number;i++) {
			if(number%i==0) { //약수 만드는 식
				System.out.println(i);
			}
		}
	
		
		
		
		//공약수 : 두 수의 공통된 약수
		//최대공약수 :공약수 중 가장 큰 수
		
		
		
		int num1 = 6;
		int num2 = 12;
		int max = 0;
		
		
	//	for (int i=1;i<=num2;i++) {
	//		if(num1%i==0 && num2%i==0) { //약수 만드는 식
	//			System.out.println(i);
	//			max = i;
		//	}
	//	}
//		System.out.println("최대공약수는" + max);
		
		
		
		for(int i=num1;; i--) {
			if(num1 % i==0 && num2 % i==0) {
				System.out.println("최대공약수:" + i);
				break;
			}
		}
		
		
		int n1 =10;
		int n2 =15;

		
		for(int i=num1;; i++) {
			if(i % n1 == 0 && i % n2 == 0) {
				System.out.println("최소공배수는" + i);
				break;
			}
			
		}
		
		
		
		
	}

}
