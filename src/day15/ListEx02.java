package day15;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;



public class ListEx02 {

	public static void main(String[] args) {
		/* 숫자를 입력 받아 리스트로 출력
		 * 출력 => 전체 합계 출력
		 * 입력 형식 String => [] => list<Inter>
		 * 45,64,23,87,65,34,98,67,65 enter
		 * */

		Scanner scan = new Scanner(System.in);
		
		List<Integer> list = new ArrayList<>();
		System.out.println("숫자입력");
		int sum =0;
		String str = scan.next();
		//String[] arr = str.split(",");
		System.out.println(Arrays.toString(str.split(",")));
		for(int i=0;i<str.split(",").length;i++) {
			sum += Integer.parseInt(str.split(",")[i]);
			list.add(Integer.parseInt(str.split(",")[i]));
		}
		System.out.println(sum);
		
		System.out.println(list);
		
		
		scan.close();
		
	}

}
