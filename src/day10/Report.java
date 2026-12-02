package day10;

import java.text.DecimalFormat;

public class Report {

	
	//한사람 성적 클래스
	//멤버변수 : 이름, 국어 , 영어, 수학, 합계, 평균, 등수 
	//생성자 : 이름, 국어, 영어, 수학 - 매개변수로 등록 
	//기본생성자도 같이 오버로딩 해서 생성
	//합계,평균 계산 먼저, 
	//출력하는 매서드-평균은 소수점 2자리 (decimalformat사용 가능) 
	//decimalformat("##.00")- 객체명.format(avg)
	//# :해당 자리수가 있으면 출력, 없으면 안함.
	//0 은 필수 . 자리수가 없으면 0으로 맞춰서 출력
	
	//멤버변수
	private String name;
	private int kor;
	private int eng;
	private int math;
	private int sum;
	private double avg;
	private int ranking;
	
	public Report() {
	} // 기본 생성자
	

	public Report(String name, int kor, int eng, int math) {
		this.name = name;
		this.kor = kor;
		this.eng = eng;
		this.math = math;
	}


	//합계
	public void sum() {
		sum = kor + eng + math;
				
	}
	
	//평균
	public void avg() {
		avg = (double) sum /3; 
	}
	
	//Decimalformat ???
	public void printInfo() {

	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getKor() {
		return kor;
	}


	public void setKor(int kor) {
		this.kor = kor;
	}


	public int getEng() {
		return eng;
	}


	public void setEng(int eng) {
		this.eng = eng;
	}


	public int getMath() {
		return math;
	}


	public void setMath(int math) {
		this.math = math;
	}


	public int getSum() {
		return sum;
	}


	public void setSum(int sum) {
		this.sum = sum;
	}


	public double getAvg() {
		return avg;
	}


	public void setAvg(double avg) {
		this.avg = avg;
	}


	public int getRanking() {
		return ranking;
	}


	public void setRanking(int ranking) {
		this.ranking = ranking;
	}


	@Override
	public String toString() {
		DecimalFormat d =new DecimalFormat("##.00");
		return "Report [name=" + name + ", kor=" + kor + ", eng=" + eng + ", math=" + math + ", sum=" + sum + ", avg="
				+ d.format(avg) + ", ranking=" + ranking + "]";
	}



}
