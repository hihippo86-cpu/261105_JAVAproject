package day15;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class List02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//리스트를 생성하여 과일 5가지 저장하고(add) - 출력 (향상된 for문,iterator 두개 사용해 보기)
		//1. 내 리스트에 "사과" 가 있으면 "사과판매" / 없으면 "재고없음"
		
		
		
		List<String> fruits = new ArrayList<>();
		
		fruits.add("사과");
		fruits.add("바나나");		
		fruits.add("포도");
		fruits.add("키위");
		fruits.add("배");
		System.out.println(fruits);
		
        for (String f : fruits) {
            System.out.println(f);
        }
        
        Iterator<String> it = fruits.iterator();
        while(it.hasNext()) {  // 요소가 있는지 확인
			String tmp = it.next();  // 요소 값 가져오기
			System.out.println(tmp);
		}
        
        
     
       if(fruits.contains("사과")) {
    	   System.out.println("사과판매");
       }else {
    	   System.out.println("재고없음");
       }
       String s = fruits.contains("사과") ? "사과판매" : "재고없음";
		System.out.println(s);
		
		if(fruits.indexOf("사과") != -1) {
			System.out.println("사과판매");
		}else {
			System.out.println("재고없음");
		}
    	   
       }
	}



//향상된- for(int temp : list) {
//	sum += temp;
//	System.out.println(temp);
//}
//System.out.println("---Iterator출력---");
//Iterator<Integer> it = list.iterator();
//while(it.hasNext()) {  // 요소가 있는지 확인
//	int tmp = it.next();  // 요소 값 가져오기
//	System.out.println(tmp);
//}