package day04;

public class For05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// 구구단만들기.

		int dan = 2;

		for (int i = 1; i <= 9; i++) {
			System.out.println(dan + "x" + i + "=" + dan * i);
			
		}
		
		
		for(int i=2; i<=9;i++) {
			for(int j=1; j<=9; j++) {
				System.out.print(j+"x"+i+"="+(j*i));
			}
			System.out.println();
		}
	}

}
