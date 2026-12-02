package day13;

public class Customer {
//	 - 멤버변수 : 고객 ID, 고객명, 등급, 포인트(적립), 적립비율
//	 * 등급체계 
//	 * Silver / Gold / VIP
//	 *  - Silver : 구매 금액의 1% 적립 / 할인은 없음
//	 *  - Gold : 구매 금액의 3% 적립 / 제품 구매시 5% 할인
//	 *  - VIP : 구매 금액의 5%적립  / 제품 구매시 10%할인
//	 *  VIP	전담 상담사 멤버 변수로 추가해서 (agentNum, agenName)
	
	
	protected String customerId;
	protected String customerName;
	protected String customerGread;
	protected int point; //포인트
	protected double ratio; //적립비율
	
	public Customer() {}
	public Customer(String customerId, String name) {
		this.customerId = customerId;
		this.customerName = name;
		this.customerGread = "Silver";
		this.ratio = 0.01;
		
	}
	//포인트 적립 메서드 => 구매금액 리턴
	/* 매개변수 : 가격 / 리턴 타입 : int
	 * 
	 * */
	
	public int calcPrice(int price) {
		this.point += (int)(price*ratio);
		return price;
	}
	
	//출력
	public void printInfo() {
		System.out.print(customerName +"님은 "+customerGread+ "고객이며, ");
		System.out.print("현재 포인트는 "+point+"점입니다.");
	}
	
	
	
	
	
	
	@Override
	public String toString() {
		return "Customer [customerId=" + customerId + ", customerName=" + customerName + ", customerGread="
				+ customerGread + ", point=" + point + ", ratio=" + ratio + "]";
	}
	
	
	
	
}
