package day15;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class Set01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// set ; 인덱스가 없음. (순서보장 x , 중복불가능)
		//정렬 안됨.
		// Hashset / TreeSet
		
		Set <Integer> set = new HashSet<>();
		set.add(1);
		set.add(2);
		set.add(1); //중복은 덮어 씀
		System.out.println(set);
		
		
		//get(index): 인덱스 값을 가져오기, set(index,값) : 변경
		//리스트에 있는 매서드는 같은 의미로 사용
		
		for (Integer i : set) {
			System.out.println(i);
			
			Iterator<Integer> it = set.iterator();
			while (it.hasNext()){
				System.out.println(it.next());
			}
		}
		
		// set 은 중복제거를 위해 사용 => list로 변환하여 사용
		List<Integer> list = new ArrayList<>(set);
		System.out.println(list);
		list.add(8);
		System.out.println(list);
	}


	}


