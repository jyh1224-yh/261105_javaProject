package Cafe;

import java.util.Scanner;

public class CoffeController {

	private final Scanner scan;
	private Coffee[] orders;
	private int index;

	// 컨트롤 호출을 여러번 하면 여러번 열러서 호출자에서 열어서 주는 경우하면 스트링이 꼬일 경우는 없어진다
	public CoffeController(Scanner scan) {
		this.scan = scan;
		this.orders = new Coffee[5];
		this.index = 0;
	}

	// 메뉴 선택 => 원래 main 에서 하던일을 여기서
	public void run() {
		while (index < orders.length) {
			System.out.println("--커피메뉴--");
			System.out.println("1. 아메리카노(2000원 / 물추가 +500원)");
			System.out.println("2. 라뗴(3500원 / 우유추가 +1000원)");
			System.out.println("3. 모카(3500원 / 초코 추가 +1500원)");
			System.out.println("0. 주문 완료 (영수증 출력)");
			System.out.println("선택");
			int menu = scan.nextInt();
			if (menu == 0) {
				break;
			}
			if (menu < 1 || menu > 3) {
				System.out.println("잘못된 선택입니다.");
				continue;
			}
			System.out.println("수량>");
			int cnt = scan.nextInt();

			System.out.println("추가 옵션을 선택하시겠습니까? (y/n");
//			char add = scan.next().charAt(0);  방법 1.
//			boolean addOption = (add == 'y') ? true :false;
			// 방법 2 : equalsIgnoreCase = 대소문자 구분 x
			// equals() : 대소문자 구분
			boolean addOption = scan.next().equalsIgnoreCase(null);

			// 선택한 옵션 menu, cnt , option 여부
			// 해당 값을 주고, Coffee 클래스를 리턴
			Coffee coffee = createCoffee(menu , cnt, addOption);
			//다형성 : coffee 타입의 배열에 자식 객체 저장
			orders[index] = coffee;
			index++;
			System.out.println("=> " + coffee.getDescription()+" 수량 :" +cnt
					+" 금액: "+ coffee.getPrice());

		}
		printCoffee();
	}

	public Coffee createCoffee(int menu, int cnt, boolean addOption) {

//		일반 스위치문 방식
//		switch(menu) {
//		case 1: return new Americano(cnt. addOption);
//		case 2: return new Latte(cnt. addOption);
//		case 3: return new Mocha(cnt. addOption);
//			default : System.out.println("잘못된 메뉴입니다."); return null;
//		}

		// 화살표 방식(많이 사용하는 추세 jdk 8,11은 못씀 jdk 14 이후부터 가능)
		return switch (menu) {
		case 1 -> new Americano(cnt, addOption);
		case 2 -> new Latte(cnt, addOption);
		case 3 -> new Mocha(cnt, addOption);
		default -> null;
		};

	}
	
	//영수증 출력 
	public void printCoffee() {
		System.out.println("----------주문 영수증------------");
		if(orders.length == 0) {
			System.out.println("주문내역이 없습니다.");
			return;
		}
		int sum = 0;
		for(int i =0; i<index;i++) {
			sum+= orders[i].getPrice();
			System.out.println((i+1)+" . " + orders[i].getDescription() +" "
					+ " 수량 :" + orders[i].qty +" 금액: "+orders[i].getPrice());
		}
	}
}