package javaProject01;

import java.util.Scanner;

public class Controller {

	private Scanner scan;
	private static final int DAY = 30;
	private static final int GoalMoney = 1000000;
	
	// 메인의 1번 게임 시작 작동 컨트롤러
	
	//StationManager sm = new StationManager(null);
	
	public Controller (Scanner scan) {
		this.scan = scan;
	}
	
	public void gameSart(Scanner sc) {
		System.out.println("==================================================\r\n"
				+ "       🚆 [ 역장 키우기 : 30일의 기적 ] 🚆\r\n"
				+ "==================================================\r\n"
				+ "당신은 낡은 기차역의 새로운 역장으로 부임했습니다.\r\n"
				+ "30일 동안 역을 성공적으로 운영하여 목표 금액을 달성하세요!\r\n"
				+ "\r\n"
				+ "[ 🎯 게임 목표 ]\r\n"
				+ "- 30일 차 마감 시 보유 자금 1,000,000원 이상 달성!\r\n"
				+ "\r\n"
				+ "[ ⚠️ 게임 오버 조건 ]\r\n"
				+ "- 자금이 0원 미만이 되어 파산할 경우\r\n"
				+ "- 승객 만족도가 0이 되어 운영권을 박탈당할 경우\r\n"
				+ "\r\n"
				+ "[ 📋 일일 업무 안내 ]\r\n"
				+ "1. 열차 청소 (-2,500원) : 청결도 +45 상승\r\n"
				+ "2. 시설 업그레이드 (레벨×12,000원) : 이용객 증가 및 만족도 +10\r\n"
				+ "3. 판매 행사 (하루 1회) : 즉각적인 자금 확보 (청결도 -10, 만족도 -5)\r\n"
				+ "4. 하루 마감 : 일일 정산 진행 (청결도 65 이상 유지 시 만족도 보너스!)\r\n"
				+ "==================================================");
		System.out.println("역 이름을 입력하세요");
		System.out.println("입력 >");
		String name = scan.next();
		StationManager sm = new StationManager(name);
		System.out.println("!!!!목표" +  DAY  +"일 까지 역을 운영하여 " + GoalMoney +"원을 달성하면 승리!!!!");
		
		for(int i =1; i<=DAY; i++) {
			System.out.println();
			System.out.println("============" + i+" 일차" +"===========");
			sm.printInfo();
			System.out.println("오늘 할 업무를 고르세요 > ");
			System.out.println("1. 역 청소 | 2. 시설 업그레이드 |3. 역내 판촉 행사 | 0. 게임 나가기");
			
			
			int choice = scan.nextInt();//유저 선택
			
			switch(choice) {
			case 1 : sm.cleanTrain(); //청소
				break;
			case 2 : sm.upGradefacility(); //시설 업그레이드
				break;
			case 3 :sm.runShop(); //판촉 운영
				break;
			case 0 : System.out.println("종료");
			break; 
			default : System.out.println("잘못된 입력입니다.");
			}
			
			if(sm.getMoney() < 0 ) { // 자금 미달 시
				System.out.println(" =_=_= GMAE OVER =_=_=");
				System.out.println("당신은 파산 하여 기업회생절차에 들어갔습니다.");
				
				return;
			}
			
			if(sm.getSatisfaction() < 0) { //만족도가 0으로 도달했을 경우
				System.out.println(" =_=_= GMAE OVER =_=_=");
				System.out.println("역관리를 부실하게 운영해 징계를 당했습니다.");
				break;
				
			}
			
			sm.endOfday();
			
			//30일 경과 (다음날로 축적?)
			if(i==DAY) {
				System.out.println();
				System.out.println("----- 30일 최종 결과-----");
				if(sm.getMoney() > GoalMoney) {
					System.out.println("목표 금액 달성! 성공했습니다.");
					break;
				} else {
					System.out.println("당신은 목표 금액을 채우지 못하였습니다.");
					System.out.println("☞  실패   ☜");
					break;
				}
				
			}
			
		}
		
		
		
	}

	

}
