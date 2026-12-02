package day19;

import java.util.ArrayList;
import java.util.List;



public class EnumCoffeeMain {

	public static void main(String[] args) {
		// 커피숍 메뉴(가격)을 enum 클래스를 완성
		// 주문 클래스 커피에 대한 메뉴, 수량,가격 => 출력 (Order Class)
		
		List<Order> orderList = new ArrayList<>();
		orderList.add(new Order(Coffee.AMERICANO,2));
		orderList.add(new Order(Coffee.LATTEE,3));
		orderList.add(new Order(Coffee.MOCHA,4));
		orderList.add(new Order(Coffee.CAPPUCCINO,6));
		
		orderList.stream().forEach(System.out::println);
		
		int total = orderList.stream()
				.mapToInt(Order::getTotalPrice)
				.sum();
		System.out.println("총금액 :" + total);
		//메뉴추가 => 출력
	

	}

}

class Order{
	private Coffee coffee;
	private int price;
	private int count;
	
	
	public Order(Coffee coffee, int count) {
		this.coffee = coffee;
		this.count = count;
		
	}
	
	//가격 계산 메서드
	public int getTotalPrice() {
		return coffee.getPrice()*count;
	}
	

	public Coffee getCoffee() {
		return coffee;
	}


	public void setCoffee(Coffee coffee) {
		this.coffee = coffee;
	}


	public int getPrice() {
		return price;
	}


	public void setPrice(int price) {
		this.price = price;
	}


	public int getCount() {
		return count;
	}


	public void setCount(int count) {
		this.count = count;
	}

	@Override
	public String toString() {
		return coffee + " * "+  count + "=>"+ getTotalPrice();
	}


	
	
	
	
}