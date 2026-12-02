package wordPackage;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class WordController {
	private List<Word> wordBook = new ArrayList<>();
	// 기본단어 등록
	// 1.단어등록|2.단어검색|3.단어수정|4.전체단어출력|5.단어삭제|6.종료

	public WordController() throws IOException {
		List<String> list = new ArrayList<>();
		List<String> list2 = new ArrayList<>(Arrays.asList("제주 귤", "에히메 귤", "와카야마 귤"));
		List<String> list3 = new ArrayList<>(Arrays.asList("논산 딸기", "후쿠오카"));
		
		list.add("경북 사과");
		list.add("영천 사과");
		list.add("영천 사과");
		wordBook.add(new Word("사과", list));

		wordBook.add(new Word("귤", list2));
		wordBook.add(new Word("딸기",list3));
		
		
		
		
	}
	
	public void outputWordBook() throws IOException {
		// 파일로 출력
		// StringBuffer 객체사용 => 추가기능 append()
		// String 확장버전
		// StringBuffer => String 객체로 변환하여 저장
		
		BufferedWriter bw = new BufferedWriter(new FileWriter("word.txt"));
		
		StringBuffer sb = new StringBuffer();
		sb.append("---단어장---\n");
		
		for(Word w : wordBook) {
			sb.append(w);
			sb.append("\n");
			
		}
		bw.write(sb.toString());
		System.out.println("파일 입력 완료");
		bw.close();
		
		
		
		
		
//		FileWriter fw = new FileWriter("word.txt");
//		
//		
//		for(int i=0; i<wordBook.size(); i++) {
//			String data =wordBook.get(i) +" \n";
//			System.out.println(data);
//			fw.write(data);
//			//fw.write("추가되는 데이터 !!\n");
//		}
//		
//		fw.close();
//		
	}
	
	public void printWordBook() {
		System.out.println("===단어장===");
		for(Word w : wordBook) {
			w.print();
		}
		
	}
	
	public void insetWord(Scanner scan) {
		// String ㄷ나어 / List<String> 뜻1, 뜻2, 뜻3
		System.out.println("단어를 입력하세요");
		String addWord = scan.next();
		//입력한 단어가 입력 받은 단어가 이미 있는 단어인지 확인
		if(wordBook.contains(new Word(addWord))) {
			System.out.println("이미 존재하는 단어 입니다.");
			return;
		}
		
		
		scan.nextLine();//이전에 입력된 enter 값을 지우기(입력 버터 비우기)
		System.out.println("뜻을 입력하세요");
		List<String> list = new ArrayList<>();
		while(true) {
			System.out.println("뜻> (종료 숫자0");
			String mean = scan.next();
			if(mean.equals("0")) {
				break;
			}
			list.add(mean);
		}
		wordBook.add(new Word(addWord, list));
		System.out.println("단어 등록 완료");
	}
	
	public void searchWord(Scanner scan) {
		System.out.println("검색하고자 하는 단어를 입력하세요");
		String u = scan.next();
		int index = wordBook.indexOf(new Word(u));
		//검색어가 없다면 -1 return
		if(index == -1) {
			System.out.println("검색 단어가 없습니다.");
			return;
		}
		
		wordBook.get(index).print();
	}
	
	public void deleteWord(Scanner scan) {
		//단어 삭제
		//list remove(index) => 값을 리턴
		//remove(Object) => boolean 리턴
		
		System.out.println("단어 입력 >");
		String u = scan.next();
		boolean ok = wordBook.remove(new Word(u));
		System.out.println(ok? "삭제완료" : "삭제할 단어 없음");
	
		
	}
	
	public void modifyWord(Scanner scan) {
		//단어수정
		//수정할 단어 입력받기
		/* 해당 word 를 wordBook에서 검색=> index
		 * get(index) 단어 가져오기
		 * 뜻 리스트 보여주기
		 * 몇번 뜻을 수정할지 숫자로 받이 => no-1 (mean 번자)
		 * 변경할 뜻 입력 받이
		 * getMen()	=> 뜻 가져오기 / setMean(no-1, 변경할 뜻)
		 * */
		System.out.println("수정할 단어를 검색하세요");
		String u = scan.next();
		
		int index = wordBook.indexOf(new Word(u));
		if(index ==-1) {
			System.out.println("없는 단어 입니다.");
			return;
		}
		wordBook.get(index).print();// 뜻 출력
		
		System.out.println(wordBook.get(index).getMean());
		System.out.println("수정할 뜻 > 번호");
		int no = scan.nextInt();
		scan.nextLine();
		System.out.println("수정할 내용");
		String mean = scan.nextLine();
		wordBook.get(index).getMean().set(no-1,mean);
		System.out.println(wordBook.get(index));
	
	}
	

}
