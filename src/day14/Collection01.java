package day14;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Collection01 {

	public static void main(String[] args) {
		// Collection FrameWork : 표준화된 방식의 자료구조
		/* List, set, Map => 인터페이스 반드시 구현 클래스로 객체를 생성
		 * 배열처럼 데이터를 묶어서 관리할 때 사용
		 * - 다형성을 이용한 객체지향적 설계를 통해 표준화된 방싯으로 제공
		 * -이미 구현되어 있느 API 를 사용하면 되기 때문에 익히고 설계하는 시간이 줄어든다.
		 * - 재사용 촉진
		 * - 컬렉션 프레임워크에서 저장할 수 있는 데이터는 오로지 객체
		 *   (기본 8개 자료형은 사용불가)
		 *   즉, int 나 double 같은 자료형은 Integer , Double 같은 형태의 래퍼클래로 Boxing 하여 사용
		 *   
		 * List, Set => 저장 데이터가 1개
		 * Map => 저장 데이터가 2개 key:value
		 * 
		 * List (배열과 동일)
		 * - 같은 타입의 값을 하나씩 저장
		 * - index 를 가진다(중복이 가능하고 순서(0번지 1번지 같은)를 보장함,)
		 * - 배열대신에 가장 많이 사용하는 구조
		 *  
		 *  
		 *  Set
		 *  - 같은 타입의 값을 하나씩 저장
		 *  -index 가 없음( 순서보장 안함. 중복 안됨)
		 *  - 중복값이 들어오면 덮어쓰기
		 *  
		 *  Map
		 *  - 값을 두개씩 저장 Key : value 쌍으로 묶어서 저장
		 *  - index 가 없지만 key 가 index 역할을 한다.
		 *  - key 중복 저장은 안됨, value 는 중복저장이 가능하다.
		 *  - key 가 중복되면 value 가 덮어 쓴다.
		 *  - 물건: 가격, 학생: 성적, 아이디: 비밀번호
		 *  
		 *  Wrapper Class (래퍼 클래스)
		 *  기본 타입에 대응되는 클래스 타입의 값을 래퍼 클래스
		 *  기본타입             클래스타입
		 *  int               Integer
		 *  char              Character
		 *  double            Double
		 *  long              Long
		 *  byte              Byte
		 *  boolean           Boolean
		 *  float             Float
		 *  short             Short
		 *  
		 *  기본 타입에서 클래스 타입으로 바꾸는 것을 박싱(boxing) 으로 표현
		 *  클래스 타입에서 기본타입은 unBoxing
		 *  
		 *  -래퍼 클래스는 산술연산을 위해 정의된 클래스가 아님
		 *  - 연산을 위해서는 언박싱으로 기본자료형으로 풀어야 연산이 가능하다.
		 *  - 객체는 값만 참조할 수가 없기 때문에 그 안에 저장된 값은 직접 변경 불가능
		 *  - 연산을 해야할 경우 언박싱 해서 기본타입으로 변경 후 연산 => 다시 박싱
		 *  
		 *  List<클래스타입> 객체명 = new 구현 클래스명<클래스타입>();
		 *  
		 *  List => ArrayList(조회), LinkedList(추가/삭제) ...
		 *  Set = > HashSet, TreeSet(정렬) ...
		 *  Set 은 index 가 없어서 순서가 없다
		 *  
		 *  Map => HashMap, TreeMap ...
		 * */
		//부모기준으로 생성
		List<Integer> list = new ArrayList<Integer>();
		
		
		//자식기준으로 생성
		ArrayList<Integer> list2 = new ArrayList<Integer>();
		
		//클래스명 생략 가능 => Object 가 됨
		ArrayList list3 = new ArrayList();
		
		//선언시 클래스 지정 => new 객체 생성시 클래스타입은 생략 가능
		List<Integer> list4 = new ArrayList<>(); //가장 많이 사용   ***<> 잘 보기
		
		//Set
		Set<Integer> set = new HashSet<>();
		
		//Map : 2개의 자료를 쌓으며 저장
		Map<String, Integer> map = new HashMap<>();
		
		

	}

}
