package GenericsProduct;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProductController {
	// 메뉴를 저장리스트
	private List<Product<String, Integer>> menu = new ArrayList<>();
	
	
	// 주문 저장 리스트
	private List<Order<String, Integer>> order = new ArrayList<>();
	
	
	public ProductController() {
		menu.add(new Product("김밥", 2000));
		menu.add(new Product("라면", 1000));
		menu.add(new Product("떡볶이", 3000));
		
	}
	
	public void insertMenu(Scanner scan) {
		System.out.println("메뉴>");
		String name = scan.next();
		System.out.println("가격>");
		int price = scan.nextInt();
		
		if(menu.contains(new Product(name))) {
			System.out.println("이미 등록되어 있는 메뉴입니다.");
			return;
		}
		menu.add(new Product(name, price));
		System.out.println("메뉴 추가 완료");
	}
	
	public void printMenu() {
		System.out.println("---메뉴 보기---");
		for(Product p : menu) {
			p.printProduct();
		}
		System.out.println("==============");
	}
	
	public void Oder(Scanner scan) {
		printMenu();
		System.out.println("주문 하세요");
		String name = scan.next();
		
		int index =menu.indexOf(new Product(name));
		if(index ==-1) {
			System.out.println("주문할게 없습니다.");
			return;
		}
		
		Product p = menu.get(index);
		int count = scan.nextInt();
		order.add(new Order(p,count));
		System.out.println(p);


	}
	
	public void OderPrint() {
		int sum=0;
		for(Order o : order	) {
			o.printOrder();
			sum+= o.getTotal();
			
		}
		System.out.println("===총합계===");
		System.out.println(sum);
		
	}
	
	
	
}
