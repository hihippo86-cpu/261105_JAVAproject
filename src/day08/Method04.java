package day08;

public class Method04 {


	
	public int[] makeRandom() {
		int[] num = new int[5];
		{
			for (int i = 0; i < 5; i++)
				num[i] = (int) (Math.random() * 100) + 0;
		}
		return num;
	}

	public void avg(int[] a) {
		if (a.length <= 0) {
			System.out.println("처리불가");

		}
		int sum = 0;
		for (int i = 0; i < a.length; i++) {
			sum = sum + a[i];
		}
		System.out.println(sum / (double) a.length);
	}
	
	public void print(int[]arr) {
		if(arr==null ) {
			return;			
		}
		for (int num :arr) {
			System.out.print( num + "  ");
		}
		System.out.println(); //줄바꿈
		
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * 매서드 활용 1. 랜덤수 0-100 점수 5개를 담는 배열을 생성하여 리턴하는 매서드 
		 * 매개변수 없음
		 * 매서드명 makeRandom
		 * 리턴타입 정수배열 int[]
		 * 
		 * 2. 점수 배열을 받아 평균값을 리턴하는 매서드 단
		 * 매개변수 정수배열 int[]arr
		 * 매서드명 avg
		 * 리터타입 더블 
		 * 
		 * 점수 배열이 없거나 객수가 0이면 처리불가 (평균을 처리할 수 없습니다.) 
		 * 3. 점수 배열을 받아 출력하는 매서드 78 89 78 45 12 이런식
		 * //접근제어자 (퍼블릭) , 리턴타입 , 메서드 명 (매개변수){ // 구현; // return 변수명; (리턴은 있을 수도 있고, 없을
		 * 수도 있고) //}
		 */
		
		
		Method04 m = new Method04();
		int[] arr = m.makeRandom();
		m.print(arr);
		m.avg(arr);
	}

}
