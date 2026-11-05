package day01;

public class exam02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int kor = 60;
		int eng = 70;
		int math = 80;

		if (kor >= 0 && kor <= 100) {
			if (eng >= 0 && eng <= 100) {
				if (math >= 0 && math <= 100) {
					System.out.println(kor + eng + math);
					System.out.println((kor + eng + math) / 3.0);

					double avg = ((kor + eng + math) / 3.0);
					if (avg >= 60) {
						System.out.println("합격");
					} else {
						System.out.println("불합격");
					}

				}

			}

		}

		System.out.println(kor >= 0 && kor <= 100 ? "점수가 올바르게 입력되었습니다" : "점수가 잘못 입력되었습니다");
		System.out.println(eng >= 0 && eng <= 100 ? "점수가 올바르게 입력되었습니다" : "점수가 잘못 입력되었습니다");
		System.out.println(math >= 0 && math <= 100 ? "점수가 올바르게 입력되었습니다" : "점수가 잘못 입력되었습니다");

	}

}


//코드에서는 안되는 케이스를 먼저 거르고 처리하는 경향 

