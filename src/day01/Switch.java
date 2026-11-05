package day01;

public class Switch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		





	int number = 5;
	switch(number % 2 ) {
	case 0:
		System.out.println("짝수");
		break;
	case 1:
		System.out.println("홀수");
		break;
		default:
			System.out.println("이상한수");
	}
	
	
	int num = 5;
	switch(num) {
	case 1:
		System.out.println("한칸전진");
		break;
	case 2:
		System.out.println("두칸전진");
		break;
	case 3:
		System.out.println("세칸전진");
		break;
	case 4:
		System.out.println("네칸전진");
		break;
	case 5:
		System.out.println("다섯칸전진");
		break;
	case 6:
		System.out.println("여섯칸전진");
		default:
			System.out.println("이상한수");
	}
	
	
	
	int month = 11;
	switch(month){
	case 3:case 4:case 5:
		System.out.println("봄");
		break;
	case 6: case7: case8:
		System.out.println("여름");
		break;
	case 9: case 10: case 11:
		System.out.println("가을");
		break;
	case 12: case 1: case 2:
		System.out.println("겨울");
		break;
		default:
	}
	
	
	
	}
	
}