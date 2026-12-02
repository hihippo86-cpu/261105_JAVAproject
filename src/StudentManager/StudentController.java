package StudentManager;

import java.util.Arrays;
import java.util.Scanner;

public class StudentController implements StudentProgram {
	Scanner scan = new Scanner(System.in);
	Student[] student = new Student[5];
	int cnt = 0;

	
	public StudentController() {
		student[0]=new Student("홍길동", "000-0000-0000", "더조은", "인천");
		student[1]=new Student("둘리", "000-0000-0000", "더조은", "인천");
		student[2]=new Student("또치", "000-0000-0000", "더조은", "인천");
		cnt=3;
	}
	

	@Override
	public void insertStudent(Scanner scan) {
		// TODO Auto-generated method stub

		System.out.println("학생 이름을 입력하세요");
		String name = scan.next();
		System.out.println("핸드폰번호를 입력하세요");
		String phone = scan.next();


		Student s = new Student(name, phone, "더조은", "인천");
		student[cnt] = s;
		cnt++;
	}

	@Override
	public void printStudentList() {
		// TODO Auto-generated method stub

		for (int i = 0; i < cnt; i++) {
			System.out.println(student[i]);
		    System.out.println("------------------------------------");
		}
	}

	@Override
	public void searchStudent(Scanner scan) {
		// TODO Auto-generated method stub
		System.out.println("조회할 학생의 이름을 입력하세요.");
		String name = scan.next();
		for (int i = 0; i < cnt; i++) {
			if (student[i].getName().equals(name)) {
				System.out.println(student[i]);
			}
		}
	}

	@Override
	public void insertSubject(Scanner scan) {
		// TODO Auto-generated method stub

		System.out.println("학생 이름을 입력하세요");
		String name = scan.next();
		
		for (int i = 0; i < cnt; i++) {
			if (student[i].getName().equals(name)) {
				
				System.out.println("과목명을 입력하세요");
				String subjectName = scan.next();

				System.out.println("수업 요일을 입력하세요");
				String subjectDate = scan.next();

				System.out.println("강의실을 입력하세요");
				String subjectRoom = scan.next();

				Subject sub = new Subject(subjectName, subjectDate, subjectRoom);
				
				student[i].getSubject()[student[i].getSubjectIndex()] = sub;
				student[i].setSubjectIndex(student[i].getSubjectIndex()+1);

			}
		}

	}

	@Override
	public void deleteSubject(Scanner scan) {
		//이름을 입력받아 수강리스트 출력
		//뒤에값을 덮어씌우기 , 뒤에값에 null 넣기.
		// TODO Auto-generated method stub
		
		System.out.println("삭제할 학생의 이름을 입력하세요.");
		String name = scan.next();
		for (int i = 0; i < cnt; i++) {
			if (student[i].getName().equals(name)) {
				System.out.println(student[i]);
			}
			}
		
		
		
	}

}
