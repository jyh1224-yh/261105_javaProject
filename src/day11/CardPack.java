package day11;

import java.util.Arrays;

public class CardPack {
	// 총 52장의 Card 객체를 배열로 저장 pack
	/*
	 * ♥A~♥K / ◆A~◆K / ♣A~♣K / ♠A~♠K
	 * 
	 * 멤버변수 : 52장의 Card 객체를 담을 수 있는 배열 + 번지 - 생성자 : pack 의 초기값을 52장의 카드로 초기화 - 메서드
	 * 1. 카드를 섞는 기능 2. 플레이어에게 한장씩 나눠주는 기능 3. 카드를 초기화 기능(나눠준 카드 회수)
	 */
	private Card[] pack = new Card[52]; // 초기값 null
	private int index;
	
	
	public CardPack() {
		String shape[] = { "♥", "♣", "◆", "♠" };
		//i => shape 번지  j => 숫자 1~13
		for (int i = 0; i < shape.length; i++) {
			for (int j = 1; j <= 13; j++) {
				Card c = new Card();
				c.setShape(shape[i]);
				c.setNum(j);
				pack[index]=c;
				index++;
			}
			System.out.println();
		}
	}
	

	public Card[] getPack() {
		return pack;
	}

	public int getIndex() {
		return index;
	}

	@Override
	public String toString() {
		return "[" + Arrays.toString(pack) + "]"+  "index=" + index;
	}
	
	
    //카드를 섞는 기능 => 배열안의 값을 랜덤으로 자리바꾸기
	public void shuffle()	{
		for(int i =0; i<pack.length; i++) {
			int random = (int)(Math.random()*pack.length); //교환할 랜덤번지
			//교환
			Card tmp = pack[i];
			pack[i] = pack[random];
			pack[random] = tmp;
		}
	}
	
	// 플레이어에게 나눠주는 기능
	// pack 배열에 가장 끝 번지의 카드 1장을 리턴
	// 리턴타입 : 카드 1장 => Card 타입 
	
	public Card pick() {
		if(index ==0) {
			return null; //줄 카드가 없기 때문에
		}
		index--;
		return pack[index];
	}
	
	
	
	//카드를 초기화 기능( 나눠준 카드 회수)
	//index 를 원래대로 회복 =>
	public void init() {
		index =52;
		shuffle();
	}
	
	
	
}
