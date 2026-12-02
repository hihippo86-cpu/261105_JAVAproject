package day15;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;
import java.util.Random;

public class Set02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 로또번호 6개 출력
		// set으로 1-45까지 랜덤수를 6개 저장
		// 출력

		Set<Integer> lotto = new HashSet<>();

		while (lotto.size() < 6) {
			int num = (int) (Math.random() * 45) + 1;
			lotto.add(num);
		}
		System.out.println(lotto);

		// 부모타입으로 선언하면 자식의 본인만 가지고 있는 메서드를 사용 못함
		// 자식 타입으로 자식 객체를 생성
		Set<Integer> set2 = new TreeSet<>();

		while (set2.size() < 6) {
			int num = (int) (Math.random() * 45) + 1;
			set2.add(num);
		}
		System.out.println(set2);
		System.out.println(((TreeSet<Integer>) set2).headSet(15));
		//headSet / tailSet  기준값 앞쪽 / 뒤쪽 출력
		//first / last  가장 앞에 있는 값, 가장 뒤에 값 출력
		//subSet(start , end)스타트는 포함 엔드는 미포함 하여 범위 값을 출력
		System.out.println(((TreeSet<Integer>) set2).subSet(10,20));
	}

}

//	public int makeRandom() {
//return (int) (Math.random() * 45) + 1;