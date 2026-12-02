package bank;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BKController {

	private List<Customer> bankList = new ArrayList<>();

	private Customer mybank; // 내계좌 리스트

	public BKController() {

		bankList.add(new Customer("우리은행", "홍길동", 1001, 100000));
		bankList.add(new Customer("우리은행", "김순애", 1002, 100000));
		bankList.add(new Customer("우리은행", "김철수", 1003, 100000));
		bankList.add(new Customer("신한은행", "홍길동", 2001, 100000));
		bankList.add(new Customer("신한은행", "짱아", 2003, 5000));
		
	}
//	public String getFiName( ) {
//		return Cname+"+"	+bankName+".txt";
//	}

 
	public void printMyAccount() {
		

	}

	public void deposit(Scanner scan) {
		System.out.println("입금 금액을 입력하세요");
		System.out.println(" > 입력");
	
		int depo = scan.nextInt(); //입력값
		
		
			System.out.println(mybank.getAccountBA() + depo);
			int m=mybank.getAccountBA();
			

			mybank.setAccountBA(depo+m);
			System.out.println(mybank);
		
		
//		System.out.println("입력이 잘못되었습니다.");
//		return;
	}

	public void withdraw(Scanner scan) {
		
		System.out.println("현재잔액 :" + mybank.getAccountBA());
		System.out.println("출금 금액을 입력하세요");
		System.out.println(" > 입력");
		
		int draw = scan.nextInt();
		if(draw > mybank.getAccountBA()) {
			System.out.println("잔액보다 초과하여 출금할 수 없습니다.");
		}
		System.out.println(mybank.getAccountBA()-draw);
		int a = mybank.getAccountBA()-draw;
		mybank.setAccountBA(a);
		System.out.println(mybank);
		

	}

	public void transfer(Scanner scan) {
//		System.out.println("보내는 분의 계좌번호를 입력하세요");
//		int m = scan.nextInt();
		int myMoney = mybank.getAccountBA();
		System.out.println("이체 가능 금액 : "+myMoney);
		System.out.println("받는 사람의 계좌번호를 입력하세요");
		int u = scan.nextInt();
		
		for(int i=0; i<bankList.size(); i++) {
			if(u == bankList.get(i).getAccountNum()) {
				System.out.println(" > 금액(이체가능금액 내에서...)");
				int m = scan.nextInt();
				int yourMoney = bankList.get(i).getAccountBA();
				bankList.get(i).setAccountBA(yourMoney+m);
				mybank.setAccountBA(myMoney-m);
				
				System.out.println(mybank);
				System.out.println(bankList.get(i));
				return;
			}
			
		}
		System.out.println("계좌가 없습니다.");
		
		
		
		
	}

	public void myname(Scanner scan) {
		// TODO Auto-generated method stub

		int menu1 = 0;
		System.out.println("====은행 선택====");
		System.out.println("1. 신한은행|2. 우리은행|3.뒤로가기");
		menu1 = scan.nextInt();
		if (menu1 < 1 || menu1 > 3) {
			System.out.println("잘못된 선택입니다.");
			return;
		}

		System.out.println("----내 계좌 확인----");
		System.out.println(" > 이름 입력");
		String name = scan.next();

		System.out.println(" > 계좌 번호 입력");
		int acountNum = scan.nextInt();

		int index = bankList.indexOf(new Customer(acountNum));

		// 이름 입력 뱅크 설정 후 -> 계좌번호는 배열로 순서대로 채우기?
		if (index != -1) {
			System.out.println("로그인 완료"); //
			mybank = bankList.get(index);
			System.out.println(mybank);
			return;
		}
		System.out.println("---등록 되어 있지 않습니다.---");
		return;

	}

}
