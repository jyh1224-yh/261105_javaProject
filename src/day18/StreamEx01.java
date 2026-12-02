package day18;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.IntStream;

public class StreamEx01 {

	public static void main(String[] args) {
		// class 생성 Student( 이름,정수)
		
		//List<Student> list
		//10명의 학생 추가
		
		//stream 구성해서 출력 =>forEach()
		
		// 모든 학생의 점수 합계 sum()  int 로 변환 
		
		// 모든 학생의 인원수 count()
		
		// 점수가 80점 이상인 학생의 인원수 filter() count()
		
		
		//이름순으로 정렬하여 출력
		
		List<Student> student = new ArrayList<Student>();
		
		student.add(new Student("hong", 38));
		student.add(new Student("kim", 78));
		student.add(new Student("lee", 67));
		student.add(new Student("naka", 37));
		student.add(new Student("mika", 75));
		student.add(new Student("jung", 68));
		student.add(new Student("chen", 45));
		student.add(new Student("eri", 23));
		student.add(new Student("aria", 99));
		
		
		//stream 구성해서 출력 =>forEach()
		student.stream().forEach(n->System.out.println(n+" "));
		
		
		//n -> student (name, score)
		// 모든 학생의 점수 합계 sum()  int 로 변환
		int sum = student.stream().mapToInt(n->n.getScore()).sum();
		System.out.println(sum);
		
		
		// 모든 학생의 인원수 count()
		long count = student.stream().count();
		System.out.println(count);
		
		
		//// 점수가 80점 이상인 학생의 인원수 filter() count()
		long count2 = student.stream().filter(n-> n.getScore()>=80).count();
		System.out.println(count2);
		
		
		//이름순으로 정렬
		student.stream().sorted(new Comparator<Student>() {

			@Override
			public int compare(Student o1, Student o2) {
				// TODO Auto-generated method stub
				return o1.getName().compareTo(o2.getName());
			}
		}).forEach(n->System.out.println(n));
		
		System.out.println("---------------------------");
		//클래스에서  직접 구련 implement => Comparable()
		student.stream().sorted().forEach(n->System.out.println(n));
	}
	

}

class Student implements Comparable<Student>{
	
	
	private String name;
	private int score;
	
	
	
	public Student() {
	}
	public Student(String name, int score) {
		this.name = name;
		this.score = score;
	}
	
	
	@Override
	public int compareTo(Student o) {
		// TODO Auto-generated method stub
		//정수기준 내림차순
		return o.getScore() - this.score;
	}
	
	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getScore() {
		return score;
	}
	public void setScore(int score) {
		this.score = score;
	}


	@Override
	public String toString() {
		return "[" + name + ": " + score + "]";
	}
	
	
	
}
