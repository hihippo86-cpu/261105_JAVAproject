package day03;

import java.util.Random;
import java.util.Scanner;

public class Exam01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 1-50까지중 랜덤수 하나 컴퓨터가 생성(유저는 몰라야해 )
		// 유저가 랜덤수를 맞추는 게임
		// 컴퓨터가 랜덤수를 생성했습니다.
		// 입력 (유저가 입력할 수 있도록)
		// 입력 하면 (예를들면 30) - 컴퓨터가 업 혹은 다운 출력해줘
		// 정답맞출때까지 반복하다 맞추면 정답!! 후 종료..

		Scanner scan = new Scanner(System.in);
		Random random = new Random();

		System.out.println("컴퓨터가 랜덤수를 생성 하였습니다.");

		int num = (int) (Math.random() * 50) + 1;
		int user;
		int count = 0;
		
		while (true) {

			System.out.println("숫자를 입력하세요.");
			user = scan.nextInt();
			count ++;
			
			if (user > num) {
				System.out.println("DOWN!");
			} else if (user < num) {
				System.out.println("UP!");
			} else {
				System.out.println("정답 입니다! ("+ count + "회)");
				break;
			}

		}

		scan.close();

	}

}
