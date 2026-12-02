package GenericsProduct;

import java.util.Scanner;

public class ProducyMain {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		ProductController pc = new ProductController();
		//Order o = new Order();
		
		
		int menu =0;
		do {
			System.out.println("===메뉴주문===");
			System.out.println("1. 메뉴추가 | 2. 메뉴보기 | 3. 제품주문 | 4. 주문내역보기| 5. 종료");
			System.out.println(" 선택 > ");
			menu = scan.nextInt();
			
			switch(menu) {
			case 1: 
				pc.insertMenu(scan);
				break;
			case 2: 
				pc.printMenu();
				break;
			case 3: 
				pc.Oder(scan);			
				break;
			case 4: 
				pc.OderPrint();
				break;
			case 5: 
				System.out.println("종료");
				break;
				default : System.out.println("잘못된 메뉴입니다.");
				
			}
		} while(menu != 5);
			
		
		
		
		
		
		
		scan.close();

	}

}
