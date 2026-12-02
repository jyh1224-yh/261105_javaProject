package day19;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class FileEx01 {

	public static void main(String[] args) {
		// writer.txt 를 읽어들여 map 저장
		// 명단 출력 / 합계 / 평균 출력
		// 정수가 80점 이상인 학생 명단 출력 => 인원수 몇명인지 출력
		Map<String, Integer> map = new HashMap<>();
		int sum = 0;
		try {
			BufferedReader br = new BufferedReader(new FileReader("writer.txt"));
			while (true) {
				String line = br.readLine();
				if (line == null) {
					break;
				}

				String[] name = line.split(", ");
				map.put(name[0], Integer.parseInt(name[1]));

			}
			for (String key : map.keySet()) {
				System.out.println(key + " : " + map.get(key));
				sum += map.get(key);

			}

			System.out.println("----80점 이상인 학생----");
			int count = 0;
			for (String key : map.keySet()) {
				if (map.get(key) >= 80) {
					count++;
					System.out.println((key + " : " + map.get(key)));
				}

			}
			System.out.println("성적우수자: "+ count );

			Map <String, Integer> result = map.entrySet().stream()
			.filter(n->n.getValue() >=80)
			.collect(Collectors.toMap(
					k->k.getKey(),
					v->v.getValue()
					));
			
			System.out.println("--------");
			System.out.println("합계: " + sum + "/ 평균: " + ((double) sum / map.size()));
			System.out.println(map);
			br.close();
			
			
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
