package day14;

import java.util.Arrays;

public class Exception06 {

	public static void main(String[] args) {
		Exception06 ec = new Exception06();
		
		try {
			int arr[] = ec.exp(5, 100, 1);
			System.out.println(Arrays.toString(arr)); // 배열이라서
		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		System.out.println("종료");
	}
	
	
	/* 배열의 길이(size)를 입력받아  해당 길이의 배열을 생성
	 * 랜덤으로(start~count) 값을 채워 리턴하는 메서드
	 * (math.random() *count) + start
	 * -count가 0보다 작거나 같다면 예외 발생
	 * -size가 0보다 작거나 같다면  예외 발생(RunTimeException)
	 * 
	 * 매개변수 : size , count , start 
	 * 리텁타입 : 배열
	 * */
	public int[] exp(int size, int count,int start) throws RuntimeException {
		if(size <=0 || count <=0) {
			throw new RuntimeException("배열의 길이가 0 이하입니다.");
		}
		
		int arr[] = new int[size];
		for(int i=0; i<size;i++) {
			arr[i] = (int)(Math.random()*count)+start;
		}
		return arr;
		
	}

}