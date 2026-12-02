package day15;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MapEx01 {

	public static void main(String[] args) {
		// Map 을 활용한 단어장 프로그램 작성
		// 단어 : 뜻 => hello : 안녕
		// 1. 단어 등록 메서드 (스캐너) | 2. 단어검색 | 3. 단어수정 |4. 전체달력 출력 | 5.단어삭제 |6. 종료
		// (그냥 쓰거나 인터페이스)
		//

		Scanner scan = new Scanner(System.in);
		WordController wt = new WordController();

		int menu = 0;
		do {
			System.out.println("===메뉴===");
			System.out.println("1. 단어등록|2. 단어검색|3. 단어수정");
			System.out.println("4. 전체단어출력|5. 단어삭제|6.종료");
			try {
				menu = scan.nextInt();
				switch (menu) {
				case 1:
					wt.insertWord(scan);
					break;
				case 2:
					wt.searchtWord(scan);
					break;
				case 3:
					wt.modifyWord(scan);
					break;
				case 4:
					wt.printWord();
					break;
				case 5:
					wt.removetWord(scan);
					break;
				case 6:
					System.out.println("종료");
					break;
				default:
					System.out.println("잘못된 메뉴");
				}

			} catch (InputMismatchException e) {  //충돌을 피하기 위해, 굳이 필요는 없지만
				System.out.println("입력값이 잘못되었습니다.");
				scan.nextLine();
			} catch (Exception e) {
				System.out.println("다시입력해주세요");
				scan.nextLine();
			}

		} while (menu != 6);

		scan.close();

	}

}
