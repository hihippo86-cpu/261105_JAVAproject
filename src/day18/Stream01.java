package day18;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.stream.Collectors;

public class Stream01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*1회용, 쓰고나면 소모되서 재사용 불가
		 * -스트림용 연산을 수행
		 * -연산을 수행하고 나면 스트림을 소모함.
		 * -스트림은 복사본 이기 때문에 기존 자룔를 변경하는 구문은 불가능
		 * -메서드 체이닝 방식 사용
		 * -스트림 만의 연산을 가지고 있음
		 * 
		 * 
		 * 
		 * 중간연산 / 최종연산
		 * 
		 * 최종연산 : 마지막 한번만
		 * -ForEach():리스트를 순회하여 요소의 값을 얻어내는 역할
		 * -sum (), average(),max(),min(),count()합계,평균,최대,최소,개수를 리턴
		 * -collect() : 스트림 내부에 남은 요소를 수집하여 원하는 형태로 변환.
		 * -toList() : 리스트로 리턴
		 * -toArray(): 배열로 리턴
		 * -findFirst():조건에 일치하는 요소 중 가장 앞에 있는 요소를 리턴
		 * -findAny():조건에 일치하는 요소 중 가장 먼저 탐색되는 요소를 리턴
		 * -anyMatch():조건에 일치하는 요소가 하나라도 있다면 true 리턴 
		 * -allMatch():모든요소가 조건에 일치하면 true 리턴
		 * -nonMatch():조건에 일치하는 요소가 없다면 true 리턴
		 * 
		 * 
		 * 
		 * 중간연산 : 여러번 중복사용
		 * -filter():조건에 맞는 결과를 필터링
		 * -distinct():중복값을 제거
		 * -map():요소를 원하는 값으로 바꿔줌 -> 형변환
		 * -sorted():정렬(오름차순)
		 * -peak():작업 실행 후 스트림 리턴
		 * -slip():스트림의 일부를 건너 뜀
		 * -limit():스트림의 일부를 잘라냄
		 * 
		 * 
		 * 
		 * 
		 */
		
		
		int arr [] = {1,2,3,4,5,6,7,8};
		int sum = 0;
		for (int i =0; i<arr.length; i++) {
			sum += arr[i];
		}
		System.out.println(sum);
		
		System.out.println("--------스트림");
		int s = Arrays.stream(arr).sum();
		System.out.println(s);
		//한번 구성된 스트림은 소모되기 때문에 굳이 변수로 저장 안함.
		
		//Optional 은 null 방지용 
		OptionalDouble od = Arrays.stream(arr).average();
		System.out.println(od);
		
		//filter 5이상인 값만 합계
		int s2 = Arrays.stream(arr).filter(n -> n>=5 ).sum();
		System.out.println(s2);
		
		//5이상의 값만 리스트로 리턴
		//IntStream 을 이용하여 조건에 맞는 값만 추출 -> List<Integer> 로 리턴
		List<Integer> list = Arrays.stream(arr)
		.filter(n->n>=5)
		.boxed() //인트스르림에서 인티저스트리믕로 바뀜
		.collect(Collectors.toList());
		System.out.println(list);
		
		
		//인트스트림으로 5이상값만 배열로 리턴
		int[] arr2 = Arrays.stream(arr)
				.filter(n -> n>=5)
				.toArray();
		System.out.println(Arrays.toString(arr2));
		
		//anyMatch
		boolean any = Arrays.stream(arr)
				.anyMatch(n -> n==7);
		System.out.println(any);
		
		//findFirst
		OptionalInt oi = Arrays.stream(arr)
		.filter(n -> n>=5)
		.findFirst();
		System.out.println(oi);
				
				
	}

}
