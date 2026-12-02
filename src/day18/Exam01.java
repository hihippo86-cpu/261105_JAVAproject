package day18;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Exam01 {

	public static void main(String[] args) {
		// 여행비용 구하기
		// Customer 클래스 생성
		// 멤버변수 : 이름 , 나이 , 비용
		// 여행비용은 15세 이상은 100만원 , 15세 미만은 80만원
		// 리스트 5명 . 가족이 패키지 여행을 떠난다고 가정했을 경우
		// 1. 비용계산 -> 총 여행 비용 -> 출력
		// 2. 고객명단 -> 이름과 나이 금액 순으로 출력 (이름순으로 정렬)
		// 3. 20살 이상 성인 명단 출력 (나이순으로 정렬)
		// 예) 이름:신형만 나이 :40세 비용:100
		// 이름:봉미선 나이:35세 비용:100
		// 이름:짱구 나이:5세 비용:80
		// 이름:짱아 나이:3세 비용:80
		// 이름:흰둥이 나이:8세 비용:80

		List<Customer> list = new ArrayList<>();

		list.add(new Customer("신형만", 40));
		list.add(new Customer("봉미선", 38));
		list.add(new Customer("짱구", 5));
		list.add(new Customer("짱아", 3));
		list.add(new Customer("흰둥이", 8));

		// 1. 총금액

		int total = list.stream().mapToInt(s -> s.getCost()).sum();
		System.out.println("총금액>" + total + "만원");

		
		// 2.고객명단
		System.out.println("---------고객명단------------");
		list.stream().sorted(new Comparator<Customer>() {

			@Override
			public int compare(Customer o1, Customer o2) {
				// TODO Auto-generated method stub
				return o1.getName().compareTo(o2.getName());
			}

		})

				.forEach(s -> System.out.println(s + " "));
		System.out.println("---------------------------");

		//20살 이상 성인 명단 출력 (나이순)
		System.out.println("------20세 이상 성인명단------");
		list.stream().filter(n -> n.getAge() >=20).sorted().forEach(n -> System.out.println(n + " "));
		System.out.println("--------------------------");
	}

}

class Customer implements Comparable <Customer> {

	private String name;
	private int age;
	private int cost;

	public Customer(String name, int age) {
		this.name = name;
		this.age = age;
		if (age >= 15) {
			this.cost = 100;
		} else {
			this.cost = 80;
		}
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public int getCost() {
		return cost;
	}

	public void setCost(int cost) {
		this.cost = cost;
	}
	
	@Override //나이순
	public int compareTo(Customer o) {
		// TODO Auto-generated method stub
		return o.getAge() - this.age;
	}
	
	@Override
	public String toString() {
		return "이름:" + name + "  나이:" + age + "세  " + "비용:" + cost +"만원";
	}
}