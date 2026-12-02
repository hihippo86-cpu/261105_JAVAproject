package day15;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Map01 {

	public static void main(String[] args) {
		// 값을 쌍으로 저장. 키:밸류
		//키는 중복 불가능. 밸류는 중복가능
		//Hashmap
		//put()으로 추가
		//get(key) 주면 밸류 리턴 함
		
		
		Map <String, Integer> map = new HashMap<>();
		map.put("사과", 1500);
		map.put("수박", 30000);
		map.put("배", 2500);
		map.put("귤", 500);
		System.out.println(map);
		map.put("귤", 1000); //중복안되서 밸류를 덮어씀
		System.out.println(map);
		System.out.println(map.get("사과"));
		//keySet() 키만 셋으로 리턴해줌
		System.out.println(map.keySet());
		System.out.println(map.values()); //밸류만 리턴
		
		//entrySet
		System.out.println(map.entrySet()); //키밸류를 한묶음으로 해서 셋으로 리턴 
		
		//containsKey 해당 키가 존재하는지 확인
		System.out.println(map.containsKey("사과"));
		
		
		//출력
		for (String key : map.keySet()) {
			System.out.println(key+":" + map.get(key));
		}
		
		//iterator
		Iterator<String> it = map.keySet().iterator();
		while(it.hasNext()) {
			String key = it.next();
			System.out.println(key +":"+map.get(key));
		}
		
		//remove(키) -키만 주면 지워줘 / remove(키,밸류) - 둘다 줘야 지워줘
		System.out.println(map.remove("사과", 1500)); //t,f로 리턴
		System.out.println(map.remove("귤"));
		System.out.println(map);
		
		//clear 
		
		map.clear();
		System.out.println(map);
		System.out.println(map.isEmpty());
	}
	
	

}
