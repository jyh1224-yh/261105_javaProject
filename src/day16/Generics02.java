package day16;

public class Generics02 {

	public static void main(String[] args) {
		GenericsPrint<Powder> powderPrint = new GenericsPrint<>();
		powderPrint.setMeterial(new Powder());
		System.out.println(powderPrint);
		
		GenericsPrint<Plastic> plasticPrint = new GenericsPrint<>();
		plasticPrint.setMeterial(new Plastic());
		System.out.println(plasticPrint);
		
		GenericsPrint print = new GenericsPrint();
		print.setMeterial("아무거나");
		System.out.println(print);

	}

}
class GenericsPrint<T>{
	private T meterial;

	public T getMeterial() {
		return meterial;
	}

	public void setMeterial(T meterial) {
		this.meterial = meterial;
	}

	@Override
	public String toString() {
		return "GenericsPrint [meterial=" + meterial + "]";
	}
	
	
	
}

class Powder{
	public String toString() {
		return "재료는 파우더 입니다.";
	}
}


class Plastic{
	public String toString() {
		return "재료는 플라스틱 입니다.";
	}
}
