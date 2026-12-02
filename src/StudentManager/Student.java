package StudentManager;

import java.util.Arrays;

public class Student {
	
	private String name;
	private String ph;
	private Subject subject[];
	int index = 0;
	
	public Student() {}
	
	public Student(String name,String ph) {
		this.name = name;
		this.subject = new Subject[5];
		this.ph = ph;
	}
	
	public void StudentAdd(Subject s) {
		subject[index] = s;
		index++;
	}
	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPh() {
		return ph;
	}
	public void setPh(String ph) {
		this.ph = ph;
	}

	@Override
	public String toString() {
		return " [name=" + name + ", ph=" + ph+ "]";
	}

	public Subject[] getSubject() {
		
		return subject;
	}

	public void setSubject(Subject[] subject) {
		this.subject = subject;
	}
	//===================================
	//removeSubject 만들어지면
	//수강 코드를 매개변수로 받아 course 배열에서 삭제하는 메서드
//	int cnt =-1;
//	for(int i=0;i<index;i++) {
//		if(couse[i].getSubjectCode().equals(SubjectCode)) {
//			cnt=i;
//			break;
//		}
//	}
//	if(cnt==1) {
//		System.out.println("찾느 ㄴ과목이 없습니다.");
//	}
//	//index를 찾았다면.. 
//	// 삭제 : cnt의 번지부터 index -1까지 뒷번지의 값을 앞으로 옮기는 작업
//	for(int i=cnt; i<index-1; i++) {
//		course[i] =course[i+1];
//	}
//	
//	//마지막 번지는 null처리
//	course[index-1] = null;
//	index--;
//	syso "수강취소 완료"

}
