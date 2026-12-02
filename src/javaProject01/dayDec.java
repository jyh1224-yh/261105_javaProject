package javaProject01;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class dayDec {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		YearMonth yerMonth = YearMonth.of(2026, 12);
		List<LocalDate> dateList = IntStream.
				rangeClosed(1, yerMonth.lengthOfMonth()).mapToObj(day -> yerMonth.atDay(day))
				.collect(Collectors.toList());
		
		System.out.println("첫째날 : " + dateList.get(0));
		System.out.println("마지막날 : " + dateList.get(dateList.size()-1));

	}
}
//List<LocalDate> dateList = IntStream.rangeClosed(1, yearMonth.lengthOfMonth())
//.mapToObj(day -> yearMonth.atDay(day))
//.collect(Collectors.toList());
//
//System.out.println("첫째 날: " + dateList.get(0)); // 2026-12-01
//System.out.println("마지막 날: " + dateList.get(dateList.size() - 1)); // 2026-12-31