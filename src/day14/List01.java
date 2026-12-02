package day14;

import java.util.ArrayList;
import java.util.List;

public class List01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		List<Integer> list = new ArrayList<>();
		System.out.println(list);
		
		
		//add():요소 추가
		list.add(100);
		System.out.println(list);
		list.add(10);
		System.out.println(list);
		
		
		//get(index):인덱스 번지 요소 가져오기
		
		System.out.println(list.get(0));
		System.out.println(list.get(1));
		
		
		//set(index,값): 값 변경하기
		
		System.out.println(list.set(0, 200));
		System.out.println(list);
		
		//remove(인덱스) : 인덱스 번지를 삭제
		//remove(오브젝) : 오브젝 값을 삭제
		System.out.println(list.remove(0));
		System.out.println(list);
		
		Integer r = 10;
		list.remove(r);
		System.out.println(list);
		
		//size() ; 리스트의 개수 -> 배열의 랭스와 같은 의미
		System.out.println(list.size());
		
		//contains(object) ; 리스트에 이 오브젝이 존재하는지 확인
		list.add(100);
		System.out.println(list);
		System.err.println(list.contains(100));
		
		//clear ; 리스트 비우기 (요소 전부 삭제)
		list.clear();
		System.out.println(list);
		System.out.println(list.isEmpty());
	}

}
