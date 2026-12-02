package StudentManager;

import java.util.Arrays;

public class Student {
	//멤버변수 : 이름,전화번호,학원이름,지점
	
	private String name;
	private String phone;
	private String academy;
	private String branch;
	//학생 1명의 수강 신청 목록 배열
	private Subject[] subject;
	private int subjectIndex; //배열의 인덱스
	
	public Student() {
	}
	
	public Student(String name, String phone,String academy, String branch) {
		this.name = name;
		this.phone = phone;
		this.academy = academy;
		this.branch = branch;
		subject = new Subject[5];
	}
	
	public int getSubjectIndex() {
		return subjectIndex;
	}

	public void setSubjectIndex(int subjectIndex) {
		this.subjectIndex = subjectIndex;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getAcademy() {
		return academy;
	}

	public void setAcademy(String academy) {
		this.academy = academy;
	}

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public Subject[] getSubject() {
		return subject;
	}

	public void setSubject(Subject[] subject) {
		this.subject = subject;
	}

	@Override
	public String toString() {
		return "학생정보[이름=" + name + ", 휴대폰=" + phone + ", 학원명=" + academy + ", 지점=" + branch
				+"]\n강의정보" + Arrays.toString(subject) +"]";
	}
	
	
	
}
