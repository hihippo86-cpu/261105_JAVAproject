package day05;

public class Exam02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//주민번호 참고하여 생년월일,성별,나이를 출력
		//String regNum = "990101-1234567"; // 1999 년생, 1은 남자, 2는 여자 
		//String regNum = "000101-1234567"; // 2000 년생 이상, 3은 남자, 4는 여자 
		//출력결과 - 생년월일(990101), 성별:남 , 나이:28세
		//int today = 2026;
		
		
		String regNum = "860922-2234567";
		int today = 2026;
		
		String birth = regNum.substring(0, 6);
		System.out.println("생년월일: "+ birth);
		
		String gender = regNum.substring(7,8);
			if (gender.equals("1") || gender.equals("3")){
				System.out.println("성별:남자");
			}else if(gender.equals("2") || gender.equals("4")) {
				System.out.println("성별 : 여자");
				}
			
			
		int year = Integer.parseInt(regNum.substring(0, 2));
			if (gender.equals("1") || gender.equals("2")){
				year = year + 1900;
			}else if (gender.equals("3") || gender.equals("4")){
				year = year + 2000;
			}
		int age = today - year;
		System.out.println("나이는 " +age+ "세 입니다.");
	}

}
