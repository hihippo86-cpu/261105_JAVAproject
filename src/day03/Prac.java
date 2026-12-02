package day03;

public class Prac {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i = 1;
		while (i <= 50) {
			if (i % 2 == 0) {
				System.out.print(i + " ");
				if (i % 10 == 0) {
					System.out.println();
				}
			}
			i++;
		}
		System.out.println();
	}
}
