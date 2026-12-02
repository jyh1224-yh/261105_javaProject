package javaProject01;

import java.util.List;

public class StationManager {
	private String name;
	private int money; // 보유 현금
	private int cleanliness; //청결도
	private int satisfaction; // 만족도
	private int Facilitylevel; // 시설 레벨 
	boolean shopOpenedToday; //판촉 행사
	
	
	private List<Day> event; // 하루 데이
	
	public void printWithDelay(String message, int millis) {
	    try {
	        Thread.sleep(millis); // 1000 = 1초
	        System.out.println(message);
	    } catch (InterruptedException e) {
	        Thread.currentThread().interrupt();
	    }
	}
	
	
	public StationManager(String name) {
		this.name = name;
		this.money = 80000;
		this.satisfaction = 50;
		this.cleanliness = 60;
		this.Facilitylevel = 1;
		
	}
	
	
	public void cleanTrain() {
		 int cleanCost = 2500;
	        if (money < cleanCost) {
	            System.out.println("청소 비용이 부족합니다.");
	            return;
	        }
	        cleanliness += 45;
	        money -= cleanCost;
	        scorefix();
	        System.out.println("열차를 청소했습니다. (청결도 +40 / 비용 -" + cleanCost + "원)");
	    }
	
	public void upGradefacility() {
		int cost = Facilitylevel*20000; // 드는 비용
		if(money<cost) { // 비용 보다 보유 자금이 부족하면
			System.out.println("돈이 부족하여 시설 업그레이드를 할 수 없습니다.");
			System.out.println(cost + "원 필요");
			return;
		}
		Facilitylevel++; // 시설 업그레이드 성공
		money-=cost; // 현재 자금 - 비용
		satisfaction += 10;  //만족도 증가
		System.out.println("시설 업그레이드를 하였습니다.");
		System.out.println("현재 시설 레벨: " + Facilitylevel);
	}
	
	public void runShop()	{
	int sale = 25000 + (Facilitylevel * 2000); // 판매 수익으로 얻는 값
	cleanliness -=15;
	satisfaction -= 5;
	shopOpenedToday = true;
	money += sale; // 보유 잔금에 판매수익 추가
	System.out.println("역에서 판매 행사을 열었습니다.");
	System.out.println("행사로 얻은 수익은 => " + sale +"원 입니다.");
		
	}
	
	public void scorefix() {
		if(satisfaction >100) 
			satisfaction =100;
		if(satisfaction <0)
			satisfaction =0;
		if(cleanliness >100)
			cleanliness =100;
		if(cleanliness <0)
			cleanliness =0;
		
	}
	
	public void endOfday() {
		int passenger = satisfaction*10 +Facilitylevel*150;
		int income = passenger*65;
		int cost = 10000+(Facilitylevel*2500);
		money += income - cost;
		cleanliness -=20;
		if(cleanliness < 30) {
			satisfaction -=10;
			System.out.println("경고 : 역이 더럽습니다. 만족도가 크게 하락합니다.");
		} else if (cleanliness <65) {
			satisfaction +=5;
			System.out.println("역이 쾌적하여 승객들의 만족도가 높습니다.");
		}
		 shopOpenedToday = false; // 다음 날을 위해 행사 제한 초기화
	        scorefix();
	        
	        System.out.println("오늘 마감 정보 : " + passenger + "명 이용 | +" + income + "원 수익 | -" + cost + "원 지출");
	        System.out.println("현재 잔액: " + money + "원 | 만족도: " + satisfaction + " | 청결도: " + cleanliness);
	}
	
	public void printInfo() {
		System.out.println("⌈———————————————————————⌉");
		System.out.println("  ¥ 보유 자금 : "+ money);
		System.out.println(" 😊 만족도 : " + satisfaction);
		System.out.println(" 🧹 청결도 : " + cleanliness);
		System.out.println(" 🛂 시설 레벨 :" + Facilitylevel);
		System.out.println("⌊———————————————————————⌋");
	}
	
	


	public int getMoney() {
		return money;
	}


	public void setMoney(int money) {
		this.money = money;
	}


	public int getCleanliness() {
		return cleanliness;
	}


	public void setCleanliness(int cleanliness) {
		this.cleanliness = cleanliness;
	}


	public int getSatisfaction() {
		return satisfaction;
	}


	public void setSatisfaction(int satisfaction) {
		this.satisfaction = satisfaction;
	}


	public int getFacilitylevel() {
		return Facilitylevel;
	}


	public void setFacilitylevel(int facilitylevel) {
		Facilitylevel = facilitylevel;
	}

	
}





