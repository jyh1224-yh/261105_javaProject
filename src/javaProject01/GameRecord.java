package javaProject01;

public class GameRecord {
	private String stname;
	private int lastmoney;
	private int satisfaction;
	private int day;
	private String result;
	
	public GameRecord(String stname, int lastmoney, int satisfaction, int day ) {
		this.stname = stname;
		this.lastmoney = lastmoney;
		this.satisfaction = satisfaction;
		this.day = day;

	}
	
	public void printResult(int number) {
		System.out.println(number + "."+ stname + "역 | "+ day+ "일차 | 자금 : " + lastmoney
				+"원 | 만족도 :  "+ satisfaction +"결과"+ result);
	}

}
