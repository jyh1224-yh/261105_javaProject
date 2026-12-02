package day15;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Map01 {

	public static void main(String[] args) {
		/* Map :  값을 쌍으로 저장 key : value
		 * - key 는 중복 불가능 / value 는 중복 가능
		 * -Map 에서 key만 때면 set 으로 때짐
		 * - HashMap
		 * 
		 * put() 추가
		 * 
		 * get(key) = value 를 리턴
		 * */
		
		Map<String, Integer> map = new HashMap<>();
		
		map.put("사과", 1500);
		map.put("수박", 20000);
		map.put("배", 5000);
		map.put("포도", 7000);
		map.put("복숭아", 9500);
		System.out.println(map);
		map.put("배", 3000); // 중복 불가능 => value 를 덮어씀
		System.out.println(map);
		
		//get
		System.out.println(map.get("사과"));
		
		//keySet()	: Key 만 set 으로 리턴
		System.out.println("=====라라라라=====");
		System.out.println(map.keySet());
		//values()	
		System.out.println(map.values());
		
		//entrySet() key = value 를 한묶음으로 Set 으로 리턴
		System.out.println(map.entrySet());
		
		//containsKey(key) : 해당 키가 존재하는지 확인 true/false
		System.out.println(map.containsKey("포도"));
		System.out.println(map.size());
		
		//출력
		for(String key : map.keySet()) {
			System.out.println(key + ":" + map.get(key)); 
		}
		
		//iterator
		System.out.println("======================");
		Iterator<String> it = map.keySet().iterator();
		while(it.hasNext()) {
			String key = it.next();
			System.out.println(key +":" + map.get(key));
		}
		
		System.out.println("======================");
		//remove(key) => value / remove(key, value) => boolean
		System.out.println(map.remove("사과", 1500));
		System.out.println(map.remove("귤"));
		System.out.println(map);
		
		//claer()
		map.clear();
		System.out.println(map);
		System.out.println(map.isEmpty());
		

	}

}
