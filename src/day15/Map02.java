package day15;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Map02 {

	public static void main(String[] args) {
		// 과목 / 점수 를 입력받는 map 을 생성
		// 과목,점수 = > 입력 받아 map 에 추가
		// 문자를 따로 받던지 같이 하던지 하되 종료 키워드가 나올 때 까지
		// (1=계속, 0= 종료)
		// 출력, 합계, 평균 출력
		Map<String, Integer> map = new HashMap<>();

		Scanner scan = new Scanner(System.in);
		
		int num=1; //계속 할거다라는 의미
		int sum=0;
		while(num!=0) {
			try {
				System.out.println("과목/ 점수 > ");
				String suj= scan.next();
				int score =scan.nextInt();
				
				map.put(suj, score);
				System.out.println("1=계속, 0=종료");
				num = scan.nextInt();
				
			} catch (Exception e) {
				System.out.println("입력값이 잘못됨");
				scan.nextLine(); //입력 버퍼 비워주기
			}
			
		}
		//System.out.println(map);
		for(String key : map.keySet()) {
			System.out.println(key+ " :"+ map.get(key));
			sum+=map.get(key);
		}
		
		System.out.println("합계: "+ sum+"/ 평균: " 
		+ (sum/(double)map.size()));
		System.out.println(map);
		
		
		
	
		
		

		
		scan.close();
	}

}
