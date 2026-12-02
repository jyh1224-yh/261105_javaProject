package GenericsProduct;

public class Order<K, V extends Number> extends Product<K, V> {
	
	private int price;
	private int count;
	private int total;
	
	
	public Order() {
		
	}
	public Order(K menu, V price, int count) {
		super(menu,price);
		this.count = count;
		totalPrice();
		
	}
	public Order(Product<K,V> p, int count) {
		super(p.getMenu(), p.getPrice());
		totalPrice();
		
	}
	

	
	//출력 print() 생성 필요
	public void printOrder() {
		System.out.println(super.getMenu() +" \t "+super.getPrice() +" \t"
	    +this.count +"\t"+ this.price + "\t : " +this.total);
	}
	//total 게산 메서드
	public void totalPrice() {
	this.total =	super.getPrice().intValue() * this.count; //int의 숫자로 바꾼다
	}
	
	public int getCount() {
		return count;
	}
	public void setCount(int count) {
		this.count = count;
	}
	public int getTotal() {
		return total;
	}
	public void setTotal(int total) {
		this.total = total;
	}
	@Override
	public String toString() {
		return "Order [count=" + count + ", total=" + total + "]";
	}
	
	

}
