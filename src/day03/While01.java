package day03;

public class While01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int i = 1;
		while (i <= 10) {
			if (i % 2 == 0) {
				System.out.println(i);

			}
			i++;

		}
		
		

		i = 0;
		while (true) {
			if(i%2==0) {
				System.out.println(i);
			}
			i++;
			if(i==11) {
				break;
			}
		}
		
				
	}
}

