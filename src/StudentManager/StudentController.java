package StudentManager;

import java.util.Arrays;
import java.util.Scanner;

public class StudentController implements StudentProgram{

	private Subject[] subjectList = new Subject[5];

	private Student[] studentList = new Student[5];
	private int stdIndex;
	
	
	
	public StudentController() {
		subjectList[0] = new Subject("java","1강의실" ,"9~13", "월,수,금");
		subjectList[1] = new Subject("AI","3강의실" ,"13~15", "월,금");
		subjectList[2] = new Subject("디자인","2강의실" ,"10~13", "월,화,목,금");
		subjectList[3] = new Subject("Htlm","5강의실" ,"18~21", "화, 목");
		subjectList[4] = new Subject("D.B","9강의실" ,"13~18", "월,금");
		
		studentList[0] = new Student("ㄱㄱㄱ", "010-1111-1111");
		studentList[1] = new Student("ㄴㄴㄴ", "070-1245-5351");
		studentList[2] = new Student("ㄷㄷㄷ", "010-6738-3411");
		
		stdIndex=3; //다움 index 고정
	}
		
	//학번을 메개변수로 받아, 학생 리스트를 보고 해당 번지를 리턴해주는 메서드
	

	@Override
	public void insertStudent(Scanner scan) {
		System.out.println("학생이름을 입력하세요");
		String name = scan.next();
		System.out.println("전화번호를 입력하세요");
		String ph = scan.next();
		Student s = new Student(name, ph);
		if(studentList.length == stdIndex) {
			//배열이 꽉 찼다면...
			Student[] sTemp = new Student[stdIndex+3];
			System.arraycopy(studentList, 0, sTemp, 0, stdIndex);
			studentList = sTemp;
		}
		studentList[stdIndex] =s;
		stdIndex++;
		System.out.println(name + ph);
		System.out.println("등록이 완료되었습니다.");
		
	}

	@Override
	public void printStudentList() {
		System.out.println("===학생 리스트를 출력합니다.===");
		for(int i=0; i<stdIndex; i++) {
			System.out.println(studentList[i]);
		
		}
		System.out.println("-----------------");
		
	}

	@Override
	public void SearchStudent(Scanner scan) {
		int menu1 = 1;
		System.out.println("===학생조회===");
		System.out.println("1.이름 검색|2.전화번호 검색|3.종료");
		menu1= scan.nextInt();
		switch (menu1) {
		case 1 : 
			System.out.println("이름을 입려하세요");
			String name = scan.next();
			for(int i=0; i<stdIndex;i++) {
				if(studentList[i].getName().equals(name)) {
					System.out.println(studentList[i]);
					if(studentList[i].getSubject() == null) {
						System.out.println("수강정보가 없습니다.");
					} else
					System.out.println(Arrays.toString(studentList[i].getSubject()));
				}
			}
			break;
		case 2 : 
			System.out.println("전화번호를 입력하세요");
			String ph = scan.next();
			for(int i=0; i<stdIndex;i++) {
				if(studentList[i].getPh().equals(ph)) {
					System.out.println(studentList[i]);
					System.out.println(Arrays.toString(studentList[i].getSubject()));
				}
			}
			break;
			
		case 3 : 
			System.out.println("종료");
			break;
			default : System.out.println("잘못된 메뉴입니다.");
		}
		
	}

	@Override
	public void insertSubject(Scanner scan) {
		System.out.println("학생 이름을 입력하세요");
		String name = scan.next();
			Subject s = subjectList[0-1];
			studentList[i].StudentAdd(s);
			
	}

	@Override
	public void deleteSubject(Scanner scan) {
		// 수강취소
		// 학번을 입력받아 해당 학생의 수강리스트 출력
		//해당 과목코드를 입력받아 수강취소
		//취소하는 번지를 삭제하고, 뒷쪽 값들을 앞으로 덮어쓰기
		
		
	}


	@Override
	public String toString() {
		return "StudentController [subjectList=" + Arrays.toString(subjectList) + ", studentList="
				+ Arrays.toString(studentList) + "]";
	}
	

}
