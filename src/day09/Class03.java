package day09;

public class Class03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//클래스 생성 , 프라이빗
		//학생이름 (스트링),국어점수(int),영어점수,수학점수를 객체로 하는 클래스 생성
		//이름(국어,영어,수학)점수를 출력하는 메서드 
		//합계 메서드 (호출하면 합계가 리턴되는 메서드)
		//평균 메서드 (호출하면 평균이 리턴되는 메서드)
		//각각 게터,세터 생성 
		
		StudentClass s1 = new StudentClass();
		
		s1.setName("홍길동");
     	System.out.println("이름은 " + s1.getName() + " 입니다.");
     	s1.setKor(80);
     	System.out.println("국어점수는 " + s1.getKor() + "점 입니다.");
     	s1.setEng(70);
     	System.out.println("영어점수는 " + s1.getEng() + "점 입니다.");
     	s1.setMath(100);
     	System.out.println("수학점수는 " + s1.getMath() + "점 입니다.");
     	
     	int sum = s1.sum();
     	System.out.println("총 점수는 " + sum+ "점 입니다.");

     	System.out.println("평균은 " + s1.avg()+"점 입니다.");
     	
     	StudentClass[] studentArr = new StudentClass[10];
     	studentArr[0] = new StudentClass();
     	studentArr[0].setName("영이");
     	studentArr[0].setKor(75);
     	studentArr[0].setEng(80);
     	studentArr[0].setMath(90);

	}

}

class StudentClass{
	
	
	private String name;
    private int kor;
    private int eng;
    private int math;
    
    public int sum() {
    	return kor + eng + math;
    }

    public int avg() {
    	return (kor + eng + math) / 3;
    }
    
    public String getName() {
    	return this.name;
    }
    
    public int getKor() {
    	return this.kor;
    }
    
    public int getEng() {
    	return this.eng;
    }
    
    public int getMath(){
    	return this.math;
    }
    
    public void setName(String name) {
        this.name = name;
        
    }
	public void setKor(int kor) {
		this.kor = kor;
	}
    
	public void setEng(int eng) {
		this.eng = eng;
	}
    
	public void setMath(int math) {
		this.math = math;
	}   
         
    
}