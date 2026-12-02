package day18;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Exam01 {

	public static void main(String[] args) {
		// 여행비용 구하기
		// Customer 클래스 생성
		// 이름, 나이, 비용
		/*
		 * 여행비용은 15세 이상은 100만원, 15세 미만은 80만원 계산 5명 가족이 패키지 여행을 떠난다고 가정했을 경우 엄,아,첫,둘,셋 1.
		 * 비용을 계산 => 총 여행 비용 => 출력 2. 고객 명단 = 이름순으로 정렬 => 출력(이름,나이,금액) 3. 20살 이상인 성인 명단
		 * 출력 => 나이순으로 정렬 => 출력
		 * 
		 * 
		 * 예) 이름 : 신형만 나이: 40 비용: 100 이름 : 봉미선 나이: 35 비용:100 이름 : 짱구 나이 : 5 비용:80 이름 :
		 * 짱아 나이 : 3 비용: 80
		 */

		List<Customer> customer = new ArrayList<Customer>();
		
		customer.add(new Customer("아리", 17, 800000));
		customer.add(new Customer("동동이", 13, 800000));
		customer.add(new Customer("엄마", 45, 1000000));
		customer.add(new Customer("아빠", 50, 1000000));
		customer.add(new Customer("선남", 17, 800000));

		customer.stream().forEach(n -> System.out.println(n + " "));

		// 총 합계 
		//Stream  객체는 Customer => int 형 변환
		int sum = customer.stream().mapToInt(n -> n.getPrice()).sum();
		System.out.println(sum);
		
		System.out.println("---------");

		// 이름 순으로
		customer.stream().sorted(new Comparator<Customer>() {

			@Override
			public int compare(Customer o1, Customer o2) {
				// TODO Auto-generated method stub
				return o1.getName().compareTo(o2.getName());
			}

		}).forEach(n -> System.out.println(n));

		// 20살 이상인 성인 명단 출력 => 나이순으로 정렬 => 출력
//		long count = customer.stream().filter(n->n.getAge()>=20).sorted().;
//		System.out.println);
		System.out.println("--------");

		customer.stream().filter(n -> n.getAge() >= 20).sorted(new Comparator<Customer>() {

			@Override
			public int compare(Customer o1, Customer o2) {
				// TODO Auto-generated method stub
				return o1.getAge() - o2.getAge();
			}

		}).forEach(n -> System.out.println(n));

	}
}

class Customer implements Comparable<Customer> {
	private String name;
	private int age;
	private int price;

	public Customer() {

	}

	public Customer(String name, int age, int price) {
		this.name = name;
		this.age = age;
		this.price = price;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "[" + name + "," + age + ", " + price + "]";
	}

	@Override
	public int compareTo(Customer o) {
		// TODO Auto-generated method stub
		return o.getAge() - this.getAge();
	}

}
