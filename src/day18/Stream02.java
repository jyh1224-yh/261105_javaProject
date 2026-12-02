package day18;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Stream02 {

	public static void main(String[] args) {
		/* ... - 중간연산 ( 여러번 중복 사용가능) - filter() :조건에 맞는 결과를 필터링 후 다음 값으로 넘겨줌 -
		 * distinct(): 중복 값 제거 - map() : 요소를 원하는 값으로 변환 => 형변환 - sorted() : 정렬(오름차순) -
		 * peek() : 작업 실행 후 스트림 리턴 - skip() : 스트림의 일부를 건너 뜀 - limit() : 스트림의 일부를 잘라냄
		 * 
		 */
		
		//list 1~20까지 랜덤수 10개 저장하는 리스트 생성
		List<Integer> list = new ArrayList<>();
		for(int i=0; i<10;i++) {
			list.add((int)(Math.random()*10));
		}
		System.out.println(list);
		
		list.stream().forEach(n-> System.out.print(n+" "));
		System.out.println();
		//중복제거 distinct()
		list.stream().distinct()
		.forEach(n-> System.out.print(n+" "));
		
		//중복제거 , 정렬
		System.out.println();
		list.stream().distinct().sorted()
		.forEach(n-> System.out.print(n+" "));
		
		
		//메서드 호출 방식
		// :: 클래스명:: 메서드명 / 객체명:: 메서드명
		// n -> n.toLowerCase() n을 소문자로 만들어서 리턴
		// => String :: toLowerCase
		list.stream().forEach(System.out::println);
		
		//sum()
		// sum(), average() 는 int 만
		//int -> Integer =>boxing
		//Integer -> int => map 을 사용하여 기본형 스트림으로 변형
		// mapToInt, mapToDouble
		int sum = list.stream().mapToInt(n->n.intValue()).sum();
		System.out.println(sum);
		
		int sum2 = list.stream().mapToInt(Integer :: intValue).sum();
		System.out.println(sum2);
		
		//stream 객체 생성 : 1회용
		Stream<Integer> stream1= Stream.of(10,20,30,40,50);
		int total = stream1.mapToInt(Integer :: intValue).sum();
		System.out.println(total);
		//int total2 = stream01.
		
		
		
		
		
	}

}
