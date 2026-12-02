package day13;

public class CustomerMain {

	public static void main(String[] args) {
		// 뱍화점 고객 등급
		/*
		 * - 일반 고객 등급 - 일반고객(적립) / 골드고객(적립+할인) / VIP고객(적립+할인 더 많음)
		 * 
		 * 고객 => Customer(부모 클래스) - 멤버변수 : 고객 ID, 고객명, 등급, 포인트(적립), 적립비율
		 * 
		 * -일반 고객(기본 등급) - Silver -기본 적립 비율 : 구매 금액의 1%적립
		 * 
		 * 등급체계 Silver / Gold / VIP - Silver : 구매 금액의 1% 적립 / 할인은 없음 - Gold : 구매 금액의 3%
		 * 적립 / 제품 구매시 5% 할인 - VIP : 구매 금액의 5%적립 / 제품 구매시 10%할인 VIP 전담 상담사 멤버 변수로 추가해서
		 * (agentNum, agenName)
		 * 
		 * 메서드 1. 포인트 적립 계산 메서드 - 구매 금액을 기준으로 포인트 적립 => 기존 포인트에 누적 적립 - 할인 여부도 체크하여 구매
		 * 금액을 리턴
		 * 
		 * 2. 출력 메서드 - 홍길동 님은 Gold 고객이며, 현재 포인트는 5000점 입니다. - 짱구 님은 VIP 고객이며, 현재 포인트는
		 * 5000점 입니다. + 전담 상다는 짱아이고, 번호는 1111입니다. (VIP만 추가
		 * 
		 * 
		 */

		VipCustomer c = new VipCustomer("1111", "홍길동", "1", "짱아");
		int price = c.calcPrice(10000);
		System.out.println("지불 금액: " + price);
		c.printInfo();

		System.out.println("-------------------");
		Customer[] customer = new Customer[10];
		customer[0] = c;
		customer[1] = new Customer("222", "김철수");
		customer[2] = new GoldCustomer("333", "유라");
		customer[3] = new Customer("444", "맹구");
		customer[4] = new VipCustomer("555", "원장님", "2", "진슈");
		customer[5] = new Customer("666", "봉미선");
		customer[7] = new Customer("777", "흰둥이");
		customer[8] = new VipCustomer("888", "흑곰","1","짱아");
		customer[9] = new GoldCustomer("999", "수지");

		System.out.println("===지불 금액과 포인트 금액 계산===");
		int price1 = 100000;

		for (int i = 0; i < customer.length; i++) {
			int salePrice = customer[i].calcPrice(price1);
			System.out.println("지불금액: " + salePrice);
			customer[i].printInfo();
			System.out.println();
		}

		price1 = 5000;

		for (int i = 0; i < customer.length; i++) {
			int salePrice = customer[i].calcPrice(price1);
			System.out.println("지불금액: " + salePrice);
			customer[i].printInfo();
			System.out.println();
		}
		
		
		//다운 캐스팅
		//상담사 짱아(1) => 철리(3)
		for(int i =0; i<customer.length;i++) {
			if(customer[i] instanceof VipCustomer) {
			VipCustomer vip =(VipCustomer)customer[i];
			if(vip.getAgentName().equals("짱아")) {
				vip.setAgentName("철이");
				vip.setAgentNum("3");
			}
			}
		}
		
		
		System.out.println("=============");
		System.out.println("--VIP고객 리스트--");
		//VIP 고객 리스트 출력
		for(int i =0; i<customer.length;i++) {
			if(customer[i] instanceof VipCustomer) {
				customer[i].printInfo(); //다운할 필요 없음
			}
		}
		
		
	}
	
	

}
