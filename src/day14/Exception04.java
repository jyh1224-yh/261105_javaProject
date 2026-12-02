package day14;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Exception04 {

	public static void main(String[] args) throws IOException {
		// IOException : Check Exception
		// Exception 많이 해볼것 
		
		InputStreamReader ir = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(ir);
		
		System.out.println("글자를 입력하세여");
		String name = " ";
		name = br.readLine(); //scan.next()랑 같은 의미
		System.out.println(name);
		
		
		//ir.close();

	}

}
