package bank;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		BankController bc = new BankController();
		
		//내 계좌 지정하기 
		//List<Customer> mybank = new ArrayList<>();
		

        bc.mybank();
        bc.myname(scan);
		
		int menu = 0;

		do {
			System.out.println("--선택--");
			System.out.println("1.입금|2.출금|3.송금");
			System.out.println("4.내계좌보기|5.파일로 내보내기");
			System.out.println("6.종료");
			System.out.println("선택>");
			menu = scan.nextInt();

			switch (menu) {
			case 1: // 처리메서드 호출
				bc.deposit(scan);
				break;
			case 2: // 처리메서드 호출
				bc.withdraw();
				break;
			case 3: // 처리메서드 호출
				bc.transfer();
				break;
			case 4: // 처리메서드 호출
				bc.printAccount();
				break;
			case 5: // 처리메서드 호출
				bc.saveFile();
				break;
			case 6:
			    System.out.println("종료!");
			    break;
			default:
			    System.out.println("잘못된 메뉴입니다.!");
			}
		} while (menu != 6);
		
		scan.close();
		

	}

}
