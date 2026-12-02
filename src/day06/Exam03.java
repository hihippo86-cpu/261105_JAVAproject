
package day06;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Exam03 {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        Random random = new Random();

        int[] num = new int[10];
        int[] comNum = new int[3];
        int[] userNum = new int[3];

        // 0~9 숫자 생성
        for (int i = 0; i < num.length; i++) {
            num[i] = i;
        }

        // 섞기
        for (int i = 0; i < num.length; i++) {

            int index = (int) (Math.random() * num.length);

            int t = num[i];
            num[i] = num[index];
            num[index] = t;
        }

        // 섞은 숫자 중 3개 가져오기
        for (int i = 0; i < comNum.length; i++) {
            comNum[i] = num[i];
        }

        while (true) {

            // 유저 넘버 입력받기
            System.out.println("유저 넘버를 입력하세요.");

            for (int i = 0; i < 3; i++) {
                userNum[i] = scan.nextInt();
            }

            int strike = 0;
            int ball = 0;

            // 스트라이크, 볼 판정
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {

                    if (comNum[i] == userNum[j]) {

                        if (i == j) {
                            strike++;
                        } else {
                            ball++;
                        }
                    }
                }
            }

            if (ball == 0 && strike == 0) {

                System.out.println("OUT!!");

            } else if (strike == 3) {

                System.out.println("정답!!");
                System.out.println("컴퓨터:" + Arrays.toString(comNum));
                break;

            } else {

                System.out.println(strike + " Strike, " + ball + " Ball");
            }
        }

        scan.close();

    }
}
