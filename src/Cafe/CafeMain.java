package Cafe;

import java.util.Scanner;

public class CafeMain {

	public static void main(String[] args) {
		// cafe
		/*
		 * 프로그램 설계서 kiosk - 메뉴명, 가격, 옵션 , 옵션 가격, 수량 ----------------------------------==
		 * - 1. 기본으로 Coffee (에스프레소) => 부모 클래스 - 2. Americaco = Coffee(2000) + 물(옵션 500)
		 * - 3. Latte = Coffee + 우유(옵션 1000) - 4. Mocha = Coffee + 포콜릿(1500)
		 * 
		 * 커피[]에 주문정보를 저장 => 영수증 출력 1. 에스프레소 | 2. 아메리카노 | 3. 라떼 |4. 모카 |5. 주문종료(영수증 출력)
		 * main 에서는 주문
		 */

		Scanner scan = new Scanner(System.in);
		CoffeController cc = new CoffeController(scan);

		cc.run();

		scan.close();

	}

}