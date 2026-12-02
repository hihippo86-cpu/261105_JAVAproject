package StudentManager;

public class Subject {
	private String subjectName;
	private String subjectDate;
	private String subjectRoom;
	
	public Subject() {
		
	}

	public Subject(String subjectName, String subjectDate, String subjectRoom) {
		this.subjectName = subjectName;
		this.subjectDate = subjectDate;
		this.subjectRoom = subjectRoom;
	}

	public String getSubjectName() {
		return subjectName;
	}

	public void setSubjectName(String subjectName) {
		this.subjectName = subjectName;
	}

	public String getSubjectDate() {
		return subjectDate;
	}

	public void setSubjectDate(String subjectDate) {
		this.subjectDate = subjectDate;
	}

	public String getSubjectRoom() {
		return subjectRoom;
	}

	public void setSubjectRoom(String subjectRoom) {
		this.subjectRoom = subjectRoom;
	}

	@Override
	public String toString() {
		return "[강의명=" + subjectName + ", 강의날짜=" + subjectDate + ", 강의실=" + subjectRoom
				+ "]";
	}

}
