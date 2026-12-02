package day15;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class WordController implements Word {
	
	
	
	//Map<String, List<String>> voca = new HashMap<>();
	
	// 하나의 단어에 뜻이 여러개인 값을 저장하기위한 클래스
//	private int no;
//	private String word;
//	private List<String> mean = new ArrayList<>();

	private Map<String, String> map = new HashMap<>();

	public WordController() {
		map.put("dog", "강아지");
		map.put("cat", "고양이");
		map.put("bird", "새");
		map.put("shark", "상어");
		map.put("tiger", "호랑이");
	}

	@Override
	public void insertWord(Scanner scan) {
		System.out.println("단어를 입력하세요");
		String name = scan.next();
		System.out.println("단어 뜻을 입력하세요");
		// 1. 앞의 단어에서 입력한 enter 이 입력버퍼에 남아있어서 다음 nextLine()에 영향을 미침
		// 2. scan.nextLine(); //이전 버처 지우시
		// 3.공백을 같이 포함하려면 nextLine();
		String re = scan.next();

		map.put(name, re);
		System.out.println("단어 등록 완료");

	}

	@Override
	public void searchtWord(Scanner scan) {
		String a = scan.next();
		//map.containsKey(a);
		if (map.containsKey(a)) {
			System.out.println(a + ":" + map.get(a));
			return;
		} else {
			System.out.println("검색결과 없음");

		}
	}

	@Override
	public void modifyWord(Scanner scan) {
		String b = scan.next();
		if (map.containsKey(b)) {
			map.replace(b, scan.next());
			
		} else {
			System.out.println("입력할 수 없음");
		}
	}

	@Override
	public void printWord() {
		//
		System.out.println("----단어장----");
		int cnt =0;
		for(String s : map.keySet()) {
			cnt++;
			System.out.println(cnt+" : "+map.get(s));
		}
		System.out.println("--------------");

	}

	@Override
	public void removetWord(Scanner scan) {
		String a = scan.next();
		if(map.remove(a) == null) {
			System.out.println("삭제할 단어가 없습니다.");
			return;
		}
		System.out.println("삭제완료");

	}

}
