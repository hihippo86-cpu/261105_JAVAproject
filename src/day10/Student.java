package day10;

import java.util.Arrays;

public class Student {

	// 학생 정보를 관리하기 위한 클래스
	// 학생의 기본정보 : 이름, 전화번호, 주소, 생년월일
	// 학원정보 : 학원명 (final)= "더조은" , 부평지점
	// 수강정보 : 수강과목 [5] (여러개 가능) , 기간 [5] 2026.11.2.~2027.5.17 (같은 번지는 같은 값으로 인지)

	// ex. 홍길동,010-1111-1111, 인천, 000505
	// 더조은, 인천지점
	// AI 풀스택, 2026.11.2.~2027.5.17
	// JAVA, 2026.10.01 ~ 2026.11.01
	// 과목을 추가하는 메서드 (수강과목이 5개를 넘어가면 배열을 늘려서 처리)
	// 각 정보를 출력하는 메서드 (수강정보 출력시 수강정보가 없다면 - "수강정보가 없습니다.")

	private String name;
	private String phoneNum;
	private String address;
	private String birth;

	private final String ACADEMY = "더조은";
	private String branch = "인천지점";

	private String[] subject = new String[5];
	private String[] period = new String[5];
	private int index = 0;

	public Student() {

	}

	public Student(String name, String phoneNum, String address, String birth) {
		this.name = name;
		this.phoneNum = phoneNum;
		this.address = address;
		this.birth = birth;

	}

	public void subjectInfo(String subject, String period) {
		this.subject[index] = subject;
		this.period[index] = period;
		index++;
	}

	public void printInfo() {
		System.out.println("========학생정보=========");
		System.out.println(name + "(" + birth + ")" + phoneNum);
	}

	public void printAcademy() {
		System.out.println("========학원정보=========");
		System.out.println(ACADEMY + "[" + branch + "]");
	}

	public void checkSubject() {
		if (index == 0) {
			System.out.println("수강정보가 없습니다.");
			return;
		}

		// 출력은 index 까지만...
		for (int i = 0; i < index; i++) {
			System.out.println(subject[i] + " / " + period[i]);
		}
	}

	public void insertSubject(String subject, String period) {
		if (index == this.subject.length) {
			String [] subjectTemp = new String[this.subject.length + 3];
			String [] periodTemp = new String[this.period.length + 3];

			System.arraycopy(this.subject, 0, subjectTemp, 0, this.subject.length);
			System.arraycopy(this.period, 0, periodTemp, 0, this.period.length);
			
			this.subject = subjectTemp;
			this.period = periodTemp;
		}
		this.subject[index] = subject;
		this.period[index] = period;
		index++;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhoneNum() {
		return phoneNum;
	}

	public void setPhoneNum(String phoneNum) {
		this.phoneNum = phoneNum;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getBirth() {
		return birth;
	}

	public void setBirth(String birth) {
		this.birth = birth;
	}

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public String[] getSubject() {
		return subject;
	}

	public void setSubject(String[] subject) {
		this.subject = subject;
	}

	public String[] getPeriod() {
		return period;
	}

	public void setPeriod(String[] period) {
		this.period = period;
	}

	public int getCount() {
		return index;
	}

	public void setCount(int count) {
		this.index = count;
	}

	public String getAcademy() {
		return ACADEMY;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", phoneNum=" + phoneNum + ", address=" + address + ", birth=" + birth
				+ ", academy=" + ACADEMY + ", branch=" + branch + ", subject=" + Arrays.toString(subject) + ", period="
				+ Arrays.toString(period) + ", count=" + index + "]";
	}

}
