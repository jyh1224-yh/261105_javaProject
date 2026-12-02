package day18;

import java.util.Arrays;
import java.util.stream.IntStream;

public class Stream03 {

	public static void main(String[] args) {
		// 
		int arr[] = {5,7,4,6,2,1,2,3,5,6,8,9,4};
		
		//스트림으로 구성하여 중복제거 하고, 정렬하여, 짝수만 출력
		Arrays.stream(arr)
		.distinct()
		.sorted()
		.filter(n->n%2==0)
		.forEach(n->System.out.println(n+" "));
		
		
		
		//스트림으로 구성하여 중복제거 하고, 정렬하여, 홀수만 배열로 리턴
		Arrays.stream(arr)
		.distinct()
		.sorted()
		.filter(n->n%2==1)
		.toArray();
		
		System.out.println(arr);
		
	}

}
