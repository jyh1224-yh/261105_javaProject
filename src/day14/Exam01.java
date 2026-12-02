package day14;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class Exam01 {

	public static void main(String[] args) {
		// list 를 생성하여 1~10까지 반복문을 이용하여 추가하고(add) => 출력(get)
		//syso(list) 말고 반복문으로 돌려서 출력
		List<Integer> list = new ArrayList<>();
		for(int i=1; i<=10; i++) {
			list.add(i);
		}
		System.out.println(list);
		
		for(int i=0; i<=list.size(); i++) {

			System.out.println(list.get(i));
		}
		
		
		// 1. index = 4 값을 11로 변경 => set
		
		System.out.println(list.set(4, 11));
		
		
		// 2. list 에 1의 값이 있는지 확인 => contains
		// list 배열과 다르게 미리 칸을 준비하지 않음
		System.out.println(list.contains(1));

		//향상된 for문
		int sum = 0;
		for(int temp : list) {
			sum+= temp;
			System.out.println(temp);
		}
		System.out.println("sum=" + sum);
		
		//Iterator (반복자) : index가 없는 구조를 출력하기 위한 객체
		// set, map 같은 index 가 없는 구조에서 사용
		// 순서와 상관없이 값을 가져올 수 있는 구문
		// 향상된 for 문과 동일하게 동작
		
		System.out.println("-----Interator-----");
		Iterator<Integer> it = list.iterator();
		while(it.hasNext()) {	//요소가 들어있는지 확인하는 것 hasNext
			int tmp =it.next(); //요소값 가져오기
			System.out.println(tmp);
			
		//indexOf(값): 해당 값의 번지를 리턴 (없으면 -1)
			System.out.println(list.indexOf(100));
			list.clear();
			list.add(45);
			list.add(78);
			list.add(65);
			System.out.println(list);
			
			//정렬
			Collections.sort(list); //오룸차순만 가능
			System.out.println(list);
			
		}
	
		
	}

}
