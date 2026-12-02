package StudentManager3;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentController03 implements StudentProgram {
//학생 목록을 저장하는 리스트
	private List<Student> studentList = new ArrayList<>();
	// 수강신청을 위한 과목 목록 리스트
	private List<Subject> subjectList = new ArrayList<>();

	public StudentController03() {
		subjectList.add(new Subject("111", "JAVA", "1강의장", "4", "월수금"));
		subjectList.add(new Subject("222", "JAVA", "1강의장", "4", "월수금"));

		studentList.add(new Student("1", "홍길동"));
		studentList.add(new Student("2", "이유라"));
		// System.out.println(list);

	}

	@Override
	public void insertStudent(Scanner scan) {
		System.out.println("학번> ");
		String num = scan.next();
		System.out.println("이름> ");
		String name = scan.next();

		// 학번을 이용하여 이미 등록괸 학생인지 검색
		if (studentList.contains(new Student(num))) {
			System.out.println("이미 등록된 학생입니다.");
			return;
		}
		studentList.add(new Student(num, name));

	}

	// 수강과목 리스트 출력
	public void printSubject() {
		System.out.println("----과목목록----");
		for (Subject s : subjectList) {
			s.printSubject();
		}
	}

	@Override
	public void printStudentList() {
		// 전체 학생 리스트 출력
		System.out.println("----학생 리스트----");
		for (Student s : studentList) {
			s.printStudent();
		}
		System.out.println("----------------");

	}

	@Override
	public void searchStudent(Scanner scan) {
		System.out.println("학번> ");
		String num = scan.next();
		// contains => 있는지 여부/ indexOf(번지를 리턴)
		int index = studentList.indexOf(new Student(num));
		if (index == -1) {
			System.out.println("검색 학생이없습니다.");
			return;
		}
		//학생 기본정보
		studentList.get(index).printStudent();
		//학생 수강정보
		studentList.get(index).printCourse();

	}

	@Override
	public void insertSubject(Scanner scan) {
		//학번을 입력 받아 있는 학생인지 확인 => 그 학생에게 수강 정보를 입력받아 전달
		System.out.println("학번");
		String num = scan.next();
		// contains => 있는지 여부/ indexOf(번지를 리턴)
		int index = studentList.indexOf(new Student(num));
		if (index == -1) {
			System.out.println("검색 학생이없습니다.");
			return;
		}
		//수강 신청 리스트 출력
		printSubject();
		//신청할 과목번호
		System.out.println("수강신청 할 과목번호> ");
		String subjectNum = scan.next();
		Subject s = new Subject(subjectNum);
		int subindex = subjectList.indexOf(s);
		if(subindex == -1 ) {
			System.out.println("해당 과목 코드는 존재하지 않습니다.");
			return;
		}
		studentList.get(index).addSubject(subjectList.get(subindex));
		//addSubject 를 Student 객체에서 안만들었다면
		//studentList.get(index).getCourse().add(subjectList.get(subindex));

	}

	@Override
	public void deleteSubject(Scanner scan) {
		//학번 검색 후 => 나의 수장신청 목록 보여주고 => 삭제할 수강번호 선택 => 선제
		System.out.println("학번> ");
		String num = scan.next();
		// contains => 있는지 여부/ indexOf(번지를 리턴)
		int index = studentList.indexOf(new Student(num));
		if (index == -1) {
			System.out.println("검색 학생이없습니다.");
			return;
		}
		studentList.get(index).printCourse();
		System.out.println("삭제할 과목 번호> ");
		String subjectCode = scan.next();
		boolean ok = studentList.get(index).removeSubject(subjectCode);
		
		System.out.println(ok? "취소완료" : "해당 과목은 없습니다.");

	}

}
