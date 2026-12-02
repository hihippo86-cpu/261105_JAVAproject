package day04;

public class For06 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//*****
	//	*****
	//	*****
	//	*****
	//	*****
	//	줄 - i , 별 개수 - j
		for (int j = 1; j<=5;j++) {
			for(int i=1;i<=j;i++) {
				System.out.print("*");
			}
			System.out.println();
			System.out.println("----------------------------");
		}
			
		for (int j = 1; j<=5;j++) {
			for(int i=1;i<=(6-j);i++) {
				System.out.print("*");
			}
			System.out.println();
			System.out.println("----------------------------");
	}

}
}
