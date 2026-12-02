package day05;

import java.util.Random;
import java.util.Scanner;

public class Exam03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//가위바위보 게임.
		//컴퓨터는 랜덤으로 0 1 2 중 지정
		//유저는 인풋으로 0 1 2 중 입력
		//0 - 가위, 1-바위, 2-보
		//컴 =0 / 나=0  이건 무승부
		//컴 = 0/ 나=1 이건 내가 승리
		//유저의 값 중 0 1 2 이외에 값을 입력되면 입력오류, 다시입력 
		Scanner scan = new Scanner(System.in);
		Random random = new Random();
		
		System.out.println("숫자를 입력하세요.(가위 = 0, 바위 = 1, 보 = 2)");
		int user = scan.nextInt();
		int com = (int)(Math.random()*3)+0;
			 
		while(user<0 || user>=3) {
			System.out.println("입력 오류입니다. 다시 입력하세요.");
			user = scan.nextInt();
		}
		
		if(com == user) {
				System.out.println("무승부 입니다.");
		}else if(user ==0 && com==2 || user==1 && com== 0 || user == 2 && com == 1) {
			System.out.println("유저가 승리했습니다.");
		}else if(com ==0 && user==2 || com ==1 && user==0 || com ==2 && user ==1) {
			System.out.println("컴퓨터가 승리했습니다.");
			}
				
	
		scan.close();

}
}
