package wordPackage;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class WordMain {

	public static void main(String[] args) throws IOException {

		Scanner scan = new Scanner(System.in);

		WordController w = new WordController();
		//w.printWordBook();

		int menu = 0;
		do {
			System.out.println("===단어장 메뉴===");
			System.out.println("1. 단어등록|2. 단어검색|3. 단어수정");
			System.out.println("4. 전체단어출력|5. 단어삭제|6.파일로 내보내|7.종료");
			try {
				menu = scan.nextInt();
				switch (menu) {
				case 1: 
					w.insetWord(scan);
					break;
				case 2:
					w.searchWord(scan);
					break;
				case 3:
					w.modifyWord(scan);
					break;
				case 4:
					w.printWordBook();
					break;
				case 5:
					w.deleteWord(scan);
					break;
				case 6 :
					w.outputWordBook();
					break;
				case 7:
					System.out.println("종료");
					break;
				default:
					System.out.println("잘못된 메유");
					break;
				}

			} catch (InputMismatchException e) {
				System.out.println("입력값이 잘못되었습니다.");
				scan.nextLine();
				// TODO: handle exception
			} catch (Exception e) {
				System.out.println("다시 입력하세요");
				e.printStackTrace();
				scan.nextLine();
			}

		} while (menu != 7);

		scan.close();

	}

}
