package Cafe;

public abstract class Coffee {
	
	protected String name;
	protected int price; // 옵션 메뉴와 가격은 해당 클래스에서 추가
	protected int qty;
	//protected String option;
	
	
	public Coffee(String name, int price, int cnt) {
		this.name = name;
		this.price = price;
		this.qty = cnt;
	}
	
	// 자식들의 가격 계산
	public abstract int getPrice();
	
	//옵션의 내용 설명
	public abstract String getDescription();
	
	

}




class Americano extends Coffee{
	
	private int extPrice = 500;
	private boolean extWater;
	
	
	public Americano(int cnt, boolean extWater) {
		super("아메리카노", 2000, cnt);
		this.extWater = extWater;
	}
	public int getExtPrice() {
		return extPrice;
	}
	public void setExtPrice(int extPrice) {
		this.extPrice = extPrice;
	}
	public boolean isExtWater() {
		return extWater;
	}
	public void setExtWater(boolean extWater) {
		this.extWater = extWater;
	}
	
	@Override
	public int getPrice() {
		// 추가 옵션 여부에 따라 추가 가격을 더해서 * 수량
		extPrice = extWater ? extPrice : 0;
		return (price + extPrice) * qty;
	}

	@Override
	public String getDescription() {
		// TODO Auto-generated method stub
		return extWater ? name + "+(물추가)" : name;
	}
	@Override
	public String toString() {
		return "Americano [extPrice=" + extPrice + ", extWater=" + extWater + "]";
	}
	
	
}





class Latte extends Coffee{
	private int extPrice = 1000;
	private boolean extMilk;
	
	public Latte(int cnt, boolean extra) {
		super("라떼",3500,cnt);
		this.extMilk = extra;
	}

	
	
	
	public int getExtPrice() {
		return extPrice;
	}




	public void setExtPrice(int extPrice) {
		this.extPrice = extPrice;
	}




	public boolean isExtMilk() {
		return extMilk;
	}




	public void setExtMilk(boolean extMilk) {
		this.extMilk = extMilk;
	}




	@Override
	public int getPrice() {
		// TODO Auto-generated method stub
		extPrice = extMilk ? extPrice : 0;
		return (price + extPrice)*qty;
	}

	@Override
	public String getDescription() {
		// TODO Auto-generated method stub
		return extMilk ? name + "+(우유추가)" : name;
	}




	@Override
	public String toString() {
		return "Latte [extPrice=" + extPrice + ", extMilk=" + extMilk + "]";
	}
	
	
	
	
}




class Mocha extends Coffee{
	
	private int extPrice = 1500;
	private  boolean extChoco;
	
	public Mocha(int cnt, boolean extra) {
		super("모카",3500,cnt);
		this.extChoco= extra;
	}

	public int getExtPrice() {
		return extPrice;
	}

	public void setExtPrice(int extPrice) {
		this.extPrice = extPrice;
	}

	public boolean isExtChoco() {
		return extChoco;
	}

	public void setExtChoco(boolean extChoco) {
		this.extChoco = extChoco;
	}

	@Override
	public int getPrice() {
		extPrice = extChoco ? extPrice : 0;
		return (price + extPrice)*qty;
	}

	@Override
	public String getDescription() {
		return extChoco ? name + "+(초코추가)" : name;
	}

	@Override
	public String toString() {
		return "Mocha [extPrice=" + extPrice + ", extChoco=" + extChoco + "]";
	}


	
}
