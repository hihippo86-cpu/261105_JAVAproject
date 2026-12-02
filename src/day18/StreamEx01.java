package day18;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StreamEx01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//class 생성 Student(이름,점수)
		//List<Student> list
		//10명의 학생 추가
		//stream 구성해서 출력 -> foreach
		//모든 학생의 점수 합계 ->sum (int로 변환 )
		//모든 학생의 인원 수 -> count
		//점수가 80점 이상인 학생 수 filter() + count()
		//이름 순으로 정렬하여 출력
		
		List<Student> list = new ArrayList<>();
		
		list.add(new Student("고양이",90));
		list.add(new Student("강아지",80));
		list.add(new Student("개구리",85));
		list.add(new Student("삐약이",95));
		list.add(new Student("하마",100));
		list.add(new Student("꽥꽥이",75));
		list.add(new Student("부엉이",65));
		list.add(new Student("꼬부기",95));
		list.add(new Student("파이리",75));
		list.add(new Student("고라파",70));
		
		list.stream().forEach(s -> System.out.print(s + " "));
		System.out.println();
		
		int sum = list.stream().mapToInt(s -> s.getScore()).sum();
		System.out.println("점수 합계:" + sum);

		
		long count = list.stream().count();
		System.out.println("총 학생수 " + count + "명");
		
		long count80 = list.stream().filter(s -> s.getScore() >=80 ).count();
		System.out.println("80점 이상인 학생 수 "+ count80 +"명");
		

		list.stream().sorted(new Comparator<Student>() {

			@Override
			public int compare(Student o1, Student o2) {
				// TODO Auto-generated method stub
				return o1.getName().compareTo(o2.getName());
			}
		})
		.forEach(s -> System.out.print(s + " "));
		System.out.println();
		
		
		//클래스에서 직접 구현. 임프리먼트 ->컴페라블
		list.stream().sorted().forEach(n -> System.out.print(n + " "));
		
		
	}		

}


class Student implements Comparable<Student>{
	private String name;
	private int score;
	
	public Student() {
		
	}
	public Student(String name, int score) {
	    this.name = name;
	    this.score = score;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getScore() {
		return score;
	}
	public void setScore(int score) {
		this.score = score;
	}

	@Override
	public String toString() {
		return  name + " " + score +"점" ;
	}
	@Override //점수기준 내림차순 
	public int compareTo(Student o) {
		// TODO Auto-generated method stub
		return o.getScore() - this.score;
	}
	
}