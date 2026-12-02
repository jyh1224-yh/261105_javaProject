package bank;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class BKMain {

	public static void main(String[] args) throws IOException {

		BKController bk = new BKController();

		Scanner scan = new Scanner(System.in);

		// 내계좌 지정

		//bk.myname(scan);

		// do while
		int menu = 0;
		do {
			System.out.println(" =====은행=====");
			System.out.println("1.내계좌 등록 |2. 입금 |3.출금|4.송금 |5. 내 계좌 보기| 6. 종료");
			try {
				menu = scan.nextInt();
				switch (menu) {
				case 1:
					bk.myname(scan);
					break;
				case 2:
					bk.deposit(scan);
					break;
				case 3:
					bk.withdraw(scan);
					break;
				case 4:
					bk.transfer(scan);
					break;
				case 5:
					bk.printMyAccount();
					break;
				case 6:
					System.out.println("종료");
					break;
				default:
					System.out.println("잘못된 메유");
					break;

				}

			} catch (InputMismatchException e) {
				System.out.println("입력값이 잘못 되었습니다.");
				scan.nextLine();
				// TODO: handle exception
			} catch (Exception e) {
				System.out.println("다시 입력하세요");
				e.printStackTrace();
				scan.nextLine();
			}

		} while (menu != 6);

		scan.close();

	}

}
